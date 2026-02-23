package edu.pnu.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
class Sido {
	private Integer id;
	private String name;
}

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
class Sigungu {
	private Integer id;
	private String name;
}

@RestController
@RequestMapping("/api")
public class DistrictController {

	private List<Sido> sidoList;
	private Map<Integer, List<Sigungu>> sigunguList = new HashMap<>();
	
	public DistrictController() {
		sidoList = List.of(
				Sido.builder().id(11).name("서울특별시").build(),
				Sido.builder().id(26).name("부산광역시").build(),
				Sido.builder().id(41).name("경기도").build()
		);
		sigunguList.put(11, List.of(
				Sigungu.builder().id(11010).name("종로구").build(),
				Sigungu.builder().id(11020).name("중구").build(),
				Sigungu.builder().id(11030).name("용산구").build(),
				Sigungu.builder().id(11040).name("성동구").build(),
				Sigungu.builder().id(11050).name("광진구").build()				
		));
		
		sigunguList.put(26, List.of(
				Sigungu.builder().id(26010).name("중구").build(),
				Sigungu.builder().id(26020).name("서구").build(),
				Sigungu.builder().id(26030).name("동구").build(),
				Sigungu.builder().id(26040).name("영도구").build(),
				Sigungu.builder().id(26050).name("부산진구").build()				
		));	
		sigunguList.put(41, List.of(
				Sigungu.builder().id(41110).name("수원시").build(),
				Sigungu.builder().id(41130).name("성남시").build(),
				Sigungu.builder().id(41150).name("의정부시").build(),
				Sigungu.builder().id(41170).name("안양시").build(),
				Sigungu.builder().id(41190).name("부천시").build()				
		));
		sigunguList.put(48, List.of(
				Sigungu.builder().id(48120).name("창원시").build(),
				Sigungu.builder().id(48170).name("진주시").build(),
				Sigungu.builder().id(48220).name("통영시").build(),
				Sigungu.builder().id(48240).name("사천시").build(),
				Sigungu.builder().id(48250).name("김해시").build()				
		));		
	}
	
	@GetMapping("/sido")
	public List<Sido> getSido() {
		return sidoList;
	}

	@GetMapping("/sigungu")
	public List<Sigungu> getSigungu(Integer sidoId) {
		System.out.println("sidoId:" + sidoId);
		return sigunguList.get(sidoId);
	}
	
	@GetMapping("/chart")
	public String getChartData(Integer location_no) {
		System.out.println("SigunguId:" + location_no);
		return "SigunguId:" + location_no;
	}

}
