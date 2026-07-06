/*
 * @Author: 王雅婷 1730884267@qq.com
 * @Date: 2026-07-06 16:37:41
 * @LastEditors: 王雅婷 1730884267@qq.com
 * @LastEditTime: 2026-07-06 16:37:43
 * @FilePath: \wyt-progect-0706-01\src\main\java\com\campus\lostfound\dto\LostItemPublishDTO.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.campus.lostfound.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

public class LostItemPublishDTO {
    @NotBlank(message = "物品名称不能为空")
    private String itemName;

    @NotNull(message = "分类不能为空")
    private Integer categoryId;

    private String description;

    @NotBlank(message = "丢失地点不能为空")
    private String lostLocation;

    @NotBlank(message = "丢失日期不能为空")
    private String lostDate;

    @NotBlank(message = "联系方式不能为空")
    private String contactInfo;

    private List<String> images;

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLostLocation() { return lostLocation; }
    public void setLostLocation(String lostLocation) { this.lostLocation = lostLocation; }
    public String getLostDate() { return lostDate; }
    public void setLostDate(String lostDate) { this.lostDate = lostDate; }
    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }
}