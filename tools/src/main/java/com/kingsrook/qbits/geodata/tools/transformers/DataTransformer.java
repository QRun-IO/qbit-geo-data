/*
 * Copyright (c) 2022-2025 QRunIO, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.geodata.tools.transformers;


import java.util.List;
import org.json.JSONObject;


/*******************************************************************************
 ** Interface for transforming source data to entity format.
 *******************************************************************************/
public interface DataTransformer
{
   /*******************************************************************************
    ** Transform raw JSON string to list of entity-formatted JSON objects.
    *******************************************************************************/
   List<JSONObject> transform(String sourceJson);
}
