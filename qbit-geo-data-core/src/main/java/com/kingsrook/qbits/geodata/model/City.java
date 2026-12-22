/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.geodata.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** City entity for geographic reference data.
 **
 ** Based on GeoNames data (cities with population > 15,000).
 ** Natural key: stateProvinceId + name
 *******************************************************************************/
@QMetaDataProducingEntity(produceTableMetaData = true, producePossibleValueSource = true)
public class City extends QRecordEntity
{
   public static final String TABLE_NAME = "city";

   @QField(isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = "stateProvince")
   private Integer stateProvinceId;

   @QField(isRequired = true, maxLength = 200)
   private String name;

   @QField(label = "ASCII Name", maxLength = 200)
   private String asciiName;

   @QField
   private Integer population;

   @QField(label = "Latitude")
   private BigDecimal latitude;

   @QField(label = "Longitude")
   private BigDecimal longitude;

   @QField(maxLength = 50, label = "Time Zone")
   private String timezone;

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
   public City withId(Integer id)
   {
      this.id = id;
      return this;
   }


   /*******************************************************************************
    ** Set the parent subdivision ID and return this instance.
    *******************************************************************************/
   public City withStateProvinceId(Integer stateProvinceId)
   {
      this.stateProvinceId = stateProvinceId;
      return this;
   }


   /*******************************************************************************
    ** Set the display name and return this instance.
    *******************************************************************************/
   public City withName(String name)
   {
      this.name = name;
      return this;
   }


   /*******************************************************************************
    ** Set the ASCII spelling of the city name and return this instance.
    *******************************************************************************/
   public City withAsciiName(String asciiName)
   {
      this.asciiName = asciiName;
      return this;
   }


   /*******************************************************************************
    ** Set the city population and return this instance.
    *******************************************************************************/
   public City withPopulation(Integer population)
   {
      this.population = population;
      return this;
   }


   /*******************************************************************************
    ** Set the latitude in degrees and return this instance.
    *******************************************************************************/
   public City withLatitude(BigDecimal latitude)
   {
      this.latitude = latitude;
      return this;
   }


   /*******************************************************************************
    ** Set the longitude in degrees and return this instance.
    *******************************************************************************/
   public City withLongitude(BigDecimal longitude)
   {
      this.longitude = longitude;
      return this;
   }


   /*******************************************************************************
    ** Set the city time zone and return this instance.
    *******************************************************************************/
   public City withTimezone(String timezone)
   {
      this.timezone = timezone;
      return this;
   }


   /*******************************************************************************
    ** Set whether the record is active and return this instance.
    *******************************************************************************/
   public City withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return this;
   }


   /*******************************************************************************
    ** Set the record creation time and return this instance.
    *******************************************************************************/
   public City withCreateDate(Instant createDate)
   {
      this.createDate = createDate;
      return this;
   }


   /*******************************************************************************
    ** Set the last modification time and return this instance.
    *******************************************************************************/
   public City withModifyDate(Instant modifyDate)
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
    ** Return the parent subdivision ID.
    *******************************************************************************/
   public Integer getStateProvinceId()
   {
      return stateProvinceId;
   }


   /*******************************************************************************
    ** Return the display name.
    *******************************************************************************/
   public String getName()
   {
      return name;
   }


   /*******************************************************************************
    ** Return the ASCII spelling of the city name.
    *******************************************************************************/
   public String getAsciiName()
   {
      return asciiName;
   }


   /*******************************************************************************
    ** Return the city population.
    *******************************************************************************/
   public Integer getPopulation()
   {
      return population;
   }


   /*******************************************************************************
    ** Return the latitude in degrees.
    *******************************************************************************/
   public BigDecimal getLatitude()
   {
      return latitude;
   }


   /*******************************************************************************
    ** Return the longitude in degrees.
    *******************************************************************************/
   public BigDecimal getLongitude()
   {
      return longitude;
   }


   /*******************************************************************************
    ** Return the city time zone.
    *******************************************************************************/
   public String getTimezone()
   {
      return timezone;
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
    ** Setter for stateProvinceId (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setStateProvinceId(Integer stateProvinceId)
   {
      this.stateProvinceId = stateProvinceId;
   }


   /*******************************************************************************
    ** Setter for name (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setName(String name)
   {
      this.name = name;
   }


   /*******************************************************************************
    ** Setter for asciiName (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setAsciiName(String asciiName)
   {
      this.asciiName = asciiName;
   }


   /*******************************************************************************
    ** Setter for population (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setPopulation(Integer population)
   {
      this.population = population;
   }


   /*******************************************************************************
    ** Setter for latitude (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setLatitude(BigDecimal latitude)
   {
      this.latitude = latitude;
   }


   /*******************************************************************************
    ** Setter for longitude (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setLongitude(BigDecimal longitude)
   {
      this.longitude = longitude;
   }


   /*******************************************************************************
    ** Setter for timezone (QRecordEntity discovers a field only from a getter and setter pair).
    *******************************************************************************/
   public void setTimezone(String timezone)
   {
      this.timezone = timezone;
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
