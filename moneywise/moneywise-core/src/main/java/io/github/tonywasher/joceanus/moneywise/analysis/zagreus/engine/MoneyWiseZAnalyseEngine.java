/*
 * MoneyWise: Finance Application
 * Copyright 2026. Tony Washer
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License.  You may obtain a copy
 * of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.  See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */

package io.github.tonywasher.joceanus.moneywise.analysis.zagreus.engine;

import io.github.tonywasher.joceanus.moneywise.analysis.atlas.buckets.MoneyWiseXAnalysis;
import io.github.tonywasher.joceanus.moneywise.analysis.atlas.buckets.MoneyWiseXAnalysisAccountBucket;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseAssetBase;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseTransaction;
import io.github.tonywasher.joceanus.moneywise.data.statics.MoneyWiseTransCategoryClass;

/**
 * Analyser Interfaces.
 */
public interface MoneyWiseZAnalyseEngine {
    /**
     * TransAnalyser interface.
     */
    interface MoneyWiseZAnalyseTransAnalyserCtl {
        /**
         * Obtain the analysis.
         *
         * @return the analysis
         */
        MoneyWiseXAnalysis getAnalysis();

        /**
         * Obtain Account bucket for asset.
         *
         * @param pAsset the asset
         * @return the bucket
         */
        MoneyWiseXAnalysisAccountBucket<?> getAccountBucket(MoneyWiseAssetBase pAsset);

        /**
         * Register analyser.
         *
         * @param pTransClass the transaction class
         * @param pAnalyser   the analyser
         */
        void registerAnalyser(MoneyWiseTransCategoryClass pTransClass,
                              MoneyWiseZAnalyseTransCategoryCtl pAnalyser);
    }

    /**
     * Trans Category analyser.
     */
    interface MoneyWiseZAnalyseTransCategoryCtl {
        /**
         * Process transaction.
         *
         * @param pTrans the transaction.
         */
        void processTransaction(MoneyWiseTransaction pTrans);
    }
}
