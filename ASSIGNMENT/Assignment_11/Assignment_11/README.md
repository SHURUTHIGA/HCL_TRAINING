# Assignment 11: HTML5, CSS3 and Bootstrap 5

Semantic student profile page with a registration form. Open `index.html` in a browser.

## Features
- Semantic `header`, `nav`, `main`, `section`, `article`, `footer`
- Registration form with labels and matching input types (front end only, no data is sent)
- CSS box model: padding, border, margin with `border-box`
- Flexbox navigation and Bootstrap 5.3.3 grid (two columns from 992px, one column below)
- Media query below 576px: stacked, centred header and tighter padding

## Screenshots
### Mobile (375px)
![Mobile view](screenshots/mobile-375px.png)
### Desktop (1440px)
![Desktop view](screenshots/desktop-1440px.png)

## Testing
Checked at 375px and 1440px: page width matched the viewport, so there was no horizontal scrolling.

## Accessibility checklist
- [x] Page language and title set
- [x] One `h1`, headings in order
- [x] Landmarks used; navigation and sections are labelled
- [x] Skip link to main content
- [x] Every form control has a label; radio buttons grouped with `fieldset` and `legend`
- [x] Required, optional and format rules stated in text
- [x] Visible focus style
- [x] Reduced motion preference respected
- [ ] Full keyboard-only walkthrough
- [ ] Screen reader test
- [ ] Contrast checked with a tool (e.g. Lighthouse)

Bootstrap is included locally under the MIT licence (`css/bootstrap-LICENSE.txt`).
