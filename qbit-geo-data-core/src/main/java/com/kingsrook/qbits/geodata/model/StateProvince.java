/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.geodata.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** State/Province entity for geographic reference data.
 **
 ** Based on ISO 3166-2 standard.
 ** Natural key: countryId + code (e.g., US + "CA" for California)
 *******************************************************************************/
@QMetaDataProducingEntity(produceTableMetaData = true, producePossibleValueSource = true)
public class StateProvince extends QRecordEntity
{
   public static final String TABLE_NAME = "stateProvince";

   @QField(isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = "country")
   private Integer countryId;

   @QField(isRequired = true, maxLength = 10, label = "Code")
   private String code;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(maxLength = 50, label = "Type")
   private String subdivisionType;  // "State", "Province", "Territory", etc.

   @QField
   private Boolean isActive = true;

   @QField
   private Instant createDate;

   @QField
   private Instant modifyDate;



   //////////////////////////////////////////////////////////////////////////////
   // Fluent setters                                                           //
   //////////////////////////////////////////////////////////////////////////////

   /*******************************************************************************
    ** Set the record ID and return this instance.
    *******************************************************************************/
   public StateProvince withId(Integer id)
   {
      this.id = id;
      return this;
   }


   /*******************************************************************************
    ** Set the parent country ID and return this instance.
    *******************************************************************************/
   public StateProvince withCountryId(Integer countryId)
   {
      this.countryId = countryId;
      return this;
   }


   /*******************************************************************************
    ** Set the subdivision code and return this instance.
    *******************************************************************************/
   public StateProvince withCode(String code)
   {
      this.code = code;
      return this;
   }


   /*******************************************************************************
    ** Set the display name and return this instance.
    *******************************************************************************/
   public StateProvince withName(String name)
   {
      this.name = name;
      return this;
   }


   /*******************************************************************************
    ** Set the administrative subdivision type and return this instance.
    *******************************************************************************/
   public StateProvince withSubdivisionType(String subdivisionType)
   {
      this.subdivisionType = subdivisionType;
      return this;
   }


   /*******************************************************************************
    ** Set whether the record is active and return this instance.
    *******************************************************************************/
   public StateProvince withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return this;
   }


   /*******************************************************************************
    ** Set the record creation time and return this instance.
    *******************************************************************************/
   public StateProvince withCreateDate(Instant createDate)
   {
      this.createDate = createDate;
      return this;
   }


   /*******************************************************************************
    ** Set the last modification time and return this instance.
    *******************************************************************************/
   public StateProvince withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return this;
   }



   //////////////////////////////////////////////////////////////////////////////
   // Getters                                                                  //
   //////////////////////////////////////////////////////////////////////////////

   /*******************************************************************************
    ** Return the record ID.
    *******************************************************************************/
   public Integer getId()
   {
      return id;
   }


   /*******************************************************************************
    ** Return the parent country ID.
    *******************************************************************************/
   public Integer getCountryId()
   {
      return countryId;
   }


   /*******************************************************************************
    ** Return the subdivision code.
    *******************************************************************************/
   public String getCode()
   {
      return code;
   }


   /*******************************************************************************
    ** Return the display name.
    *******************************************************************************/
   public String getName()
   {
      return name;
   }


   /*******************************************************************************
    ** Return the administrative subdivision type.
    *******************************************************************************/
   public String getSubdivisionType()
   {
      return subdivisionType;
   }


   /*******************************************************************************
    ** Return whether the record is active.
    *******************************************************************************/
   public Boolean getIsActive()
   {
      return isActive;
   }


   /*******************************************************************************
    ** Return the record creation time.
    *******************************************************************************/
   public Instant getCreateDate()
   {
      return createDate;
   }


   /*******************************************************************************
    ** Return the last modification time.
    *******************************************************************************/
   public Instant getModifyDate()
   {
      return modifyDate;
   }


   /*******************************************************************************
    ** Setter for id (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setId(Integer id)
   {
      this.id = id;
   }


   /*******************************************************************************
    ** Setter for countryId (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setCountryId(Integer countryId)
   {
      this.countryId = countryId;
   }


   /*******************************************************************************
    ** Setter for code (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setCode(String code)
   {
      this.code = code;
   }


   /*******************************************************************************
    ** Setter for name (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setName(String name)
   {
      this.name = name;
   }


   /*******************************************************************************
    ** Setter for subdivisionType (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setSubdivisionType(String subdivisionType)
   {
      this.subdivisionType = subdivisionType;
   }


   /*******************************************************************************
    ** Setter for isActive (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setIsActive(Boolean isActive)
   {
      this.isActive = isActive;
   }


   /*******************************************************************************
    ** Setter for createDate (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setCreateDate(Instant createDate)
   {
      this.createDate = createDate;
   }


   /*******************************************************************************
    ** Setter for modifyDate (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
   }
}
