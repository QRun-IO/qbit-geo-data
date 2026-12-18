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
 ** Country entity for geographic reference data.
 **
 ** Based on ISO 3166-1 standard.
 ** Natural key: alpha2Code (e.g., "US", "CA", "MX")
 *******************************************************************************/
@QMetaDataProducingEntity(produceTableMetaData = true, producePossibleValueSource = true)
public class Country extends QRecordEntity
{
   public static final String TABLE_NAME = "country";

   @QField(isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, maxLength = 2, label = "Alpha-2 Code")
   private String alpha2Code;

   @QField(maxLength = 3, label = "Alpha-3 Code")
   private String alpha3Code;

   @QField(label = "Numeric Code")
   private Integer numericCode;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(maxLength = 100, label = "Official Name")
   private String officialName;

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
   public Country withId(Integer id)
   {
      this.id = id;
      return this;
   }


   /*******************************************************************************
    ** Set the two-letter country code and return this instance.
    *******************************************************************************/
   public Country withAlpha2Code(String alpha2Code)
   {
      this.alpha2Code = alpha2Code;
      return this;
   }


   /*******************************************************************************
    ** Set the three-letter country code and return this instance.
    *******************************************************************************/
   public Country withAlpha3Code(String alpha3Code)
   {
      this.alpha3Code = alpha3Code;
      return this;
   }


   /*******************************************************************************
    ** Set the numeric country code and return this instance.
    *******************************************************************************/
   public Country withNumericCode(Integer numericCode)
   {
      this.numericCode = numericCode;
      return this;
   }


   /*******************************************************************************
    ** Set the display name and return this instance.
    *******************************************************************************/
   public Country withName(String name)
   {
      this.name = name;
      return this;
   }


   /*******************************************************************************
    ** Set the official country name and return this instance.
    *******************************************************************************/
   public Country withOfficialName(String officialName)
   {
      this.officialName = officialName;
      return this;
   }


   /*******************************************************************************
    ** Set whether the record is active and return this instance.
    *******************************************************************************/
   public Country withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return this;
   }


   /*******************************************************************************
    ** Set the record creation time and return this instance.
    *******************************************************************************/
   public Country withCreateDate(Instant createDate)
   {
      this.createDate = createDate;
      return this;
   }


   /*******************************************************************************
    ** Set the last modification time and return this instance.
    *******************************************************************************/
   public Country withModifyDate(Instant modifyDate)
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
    ** Return the two-letter country code.
    *******************************************************************************/
   public String getAlpha2Code()
   {
      return alpha2Code;
   }


   /*******************************************************************************
    ** Return the three-letter country code.
    *******************************************************************************/
   public String getAlpha3Code()
   {
      return alpha3Code;
   }


   /*******************************************************************************
    ** Return the numeric country code.
    *******************************************************************************/
   public Integer getNumericCode()
   {
      return numericCode;
   }


   /*******************************************************************************
    ** Return the display name.
    *******************************************************************************/
   public String getName()
   {
      return name;
   }


   /*******************************************************************************
    ** Return the official country name.
    *******************************************************************************/
   public String getOfficialName()
   {
      return officialName;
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
    ** Setter for alpha2Code (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setAlpha2Code(String alpha2Code)
   {
      this.alpha2Code = alpha2Code;
   }


   /*******************************************************************************
    ** Setter for alpha3Code (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setAlpha3Code(String alpha3Code)
   {
      this.alpha3Code = alpha3Code;
   }


   /*******************************************************************************
    ** Setter for numericCode (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setNumericCode(Integer numericCode)
   {
      this.numericCode = numericCode;
   }


   /*******************************************************************************
    ** Setter for name (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setName(String name)
   {
      this.name = name;
   }


   /*******************************************************************************
    ** Setter for officialName (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setOfficialName(String officialName)
   {
      this.officialName = officialName;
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
