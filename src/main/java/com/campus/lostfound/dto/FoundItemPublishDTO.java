/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:37:48
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:37:51
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\dto\FoundItemPublishDTO.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

public class FoundItemPublishDTO {
    @NotBlank(message = "物品名称不能为空")
    private String itemName;

    @NotNull(message = "分类不能为空")
    private Integer categoryId;

    private String description;

    @NotBlank(message = "捡到地点不能为空")
    private String foundLocation;

    @NotBlank(message = "捡到日期不能为空")
    private String foundDate;

    @NotBlank(message = "联系方式不能为空")
    private String contactInfo;

    private List<String> images;

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getFoundLocation() { return foundLocation; }
    public void setFoundLocation(String foundLocation) { this.foundLocation = foundLocation; }
    public String getFoundDate() { return foundDate; }
    public void setFoundDate(String foundDate) { this.foundDate = foundDate; }
    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }
}