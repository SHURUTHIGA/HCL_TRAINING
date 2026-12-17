package com.society.community.notice.repository;

import com.society.community.notice.entity.Notice;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface NoticeRepository extends JpaRepository<Notice, Long> {

	boolean existsByTitleIgnoreCaseAndPublishDateAndActiveTrue(String title, LocalDate publishDate);

	boolean existsByTitleIgnoreCaseAndPublishDateAndActiveTrueAndIdNot(
			String title, LocalDate publishDate, Long id);

	@Query("""
			select notice from Notice notice
			where notice.active = true
			  and notice.publishDate <= :currentDate
			  and (notice.expiryDate is null or notice.expiryDate >= :currentDate)
			order by notice.publishDate desc, notice.id desc
			""")
	List<Notice> findCurrentlyActive(@Param("currentDate") LocalDate currentDate);
}
