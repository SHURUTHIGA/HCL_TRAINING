"""Save the 10 most severe open issues to sonar/reports/. Needs a User Token in SONAR_TOKEN."""
import base64
import json
import os
import pathlib
import urllib.request

URL = ("http://localhost:9000/api/issues/search"
       "?components=books-api&resolved=false&s=SEVERITY&asc=false&ps=10")


def to_markdown(data):
    rows = [f"Open issues in total: {data['total']}", "",
            "| # | Severity | Rule | File | Line | Message |", "|---|---|---|---|---|---|"]
    for number, issue in enumerate(data["issues"], 1):
        file = issue["component"].split(":", 1)[-1]
        message = issue["message"].replace("|", "\\|")
        rows.append(f"| {number} | {issue['severity']} | {issue['rule']} | {file} "
                    f"| {issue.get('line', '-')} | {message} |")
    return "\n".join(rows) + "\n"


def main():
    auth = base64.b64encode(f"{os.environ['SONAR_TOKEN']}:".encode()).decode()
    request = urllib.request.Request(URL, headers={"Authorization": f"Basic {auth}"})
    with urllib.request.urlopen(request, timeout=30) as response:
        data = json.load(response)
    folder = pathlib.Path(__file__).parent / "reports"
    folder.mkdir(exist_ok=True)
    # The first run is kept as "before"; later runs overwrite "after".
    target = folder / "top10-before.md"
    if target.exists():
        target = folder / "top10-after.md"
    target.write_text(to_markdown(data), encoding="utf-8")
    print(f"Saved {target}")


if __name__ == "__main__":
    main()
