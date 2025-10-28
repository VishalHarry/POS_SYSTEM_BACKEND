package com.authSystem.Responses;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PagableResponse<T> {
	 private List<T> content;
	    private int pageNum;
	    private int pageSize;
	    private Long totalElement;
	    private int totalPage;
	    private boolean lastPage;

}
