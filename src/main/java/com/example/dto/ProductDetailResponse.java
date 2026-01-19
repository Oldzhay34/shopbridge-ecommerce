package com.example.dto;

public class ProductDetailResponse {
    private ProductDto product;
    private CategoryDto category;

    public ProductDetailResponse() {}

    public ProductDetailResponse(ProductDto product, CategoryDto category) {
        this.product = product;
        this.category = category;
    }

    public ProductDto getProduct() {
        return product;
    }
    public void setProduct(ProductDto product) {
        this.product = product;
    }
    public CategoryDto getCategory() {
        return category;
    }
    public void setCategory(CategoryDto category) {
        this.category = category;
    }


    public static class CategoryDto {
        private String name;

        public CategoryDto() {}
        public CategoryDto(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }
}
