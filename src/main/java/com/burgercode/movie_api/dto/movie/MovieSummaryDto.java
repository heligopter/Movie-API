package com.burgercode.movie_api.dto.movie;

public class MovieSummaryDto {

    private Long id;
    private String title;
    private Integer releaseYear;

    public MovieSummaryDto() {}
    
    public MovieSummaryDto(Long id, String title, Integer releaseYear) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}
    
    public Integer getReleaseYear() {return releaseYear;}
    public void setReleaseYear(Integer releaseYear) {this.releaseYear = releaseYear;}
}
