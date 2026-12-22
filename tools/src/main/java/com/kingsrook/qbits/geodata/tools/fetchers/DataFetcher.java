/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.geodata.tools.fetchers;


import java.io.IOException;


/*******************************************************************************
 ** Interface for fetching geographic data from external sources.
 *******************************************************************************/
public interface DataFetcher
{
   /*******************************************************************************
    ** Fetch countries data as raw JSON string.
    *******************************************************************************/
   String fetchCountries() throws IOException;



   /*******************************************************************************
    ** Fetch states/provinces data as raw JSON string.
    *******************************************************************************/
   String fetchStates() throws IOException;



   /*******************************************************************************
    ** Fetch cities data as raw JSON string.
    *******************************************************************************/
   String fetchCities() throws IOException;
}
