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

package io.github.tonywasher.joceanus.moneywise.analysis.zagreus.control;

import io.github.tonywasher.joceanus.moneywise.analysis.atlas.base.MoneyWiseXAnalysisEvent;
import io.github.tonywasher.joceanus.moneywise.analysis.atlas.buckets.MoneyWiseXAnalysis;
import io.github.tonywasher.joceanus.moneywise.analysis.atlas.buckets.MoneyWiseXAnalysisAccountBucket;
import io.github.tonywasher.joceanus.moneywise.analysis.zagreus.control.MoneyWiseZAnalyserControl.MoneyWiseZAnalyserEventAnalyserCtl;
import io.github.tonywasher.joceanus.moneywise.analysis.zagreus.engine.MoneyWiseZAnalyseEngine.MoneyWiseZAnalyseTransAnalyserCtl;
import io.github.tonywasher.joceanus.moneywise.analysis.zagreus.engine.MoneyWiseZAnalyseEngine.MoneyWiseZAnalyseTransCategoryCtl;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseAssetBase;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseCash;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseDeposit;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseLoan;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWisePortfolio;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseTransaction;
import io.github.tonywasher.joceanus.moneywise.data.statics.MoneyWiseTransCategoryClass;
import io.github.tonywasher.joceanus.moneywise.exc.MoneyWiseLogicException;
import io.github.tonywasher.joceanus.oceanus.base.OceanusException;

import java.util.EnumMap;
import java.util.Map;

/**
 * Transaction analyser.
 */
public class MoneyWiseZAnalyserTransAnalyser
        implements MoneyWiseZAnalyseTransAnalyserCtl {
    /**
     * The analysis.
     */
    private final MoneyWiseXAnalysis theAnalysis;

    /**
     * The transaction analyser map.
     */
    private final Map<MoneyWiseTransCategoryClass, MoneyWiseZAnalyseTransCategoryCtl> theAnalysisMap;

    /**
     * Constructor.
     *
     * @param pAnalyser the analyser
     */
    MoneyWiseZAnalyserTransAnalyser(final MoneyWiseZAnalyserEventAnalyserCtl pAnalyser) {
        /* Store details */
        theAnalysis = pAnalyser.getAnalysis();

        /* Create analyser map */
        theAnalysisMap = new EnumMap<>(MoneyWiseTransCategoryClass.class);
    }

    @Override
    public MoneyWiseXAnalysis getAnalysis() {
        return theAnalysis;
    }

    /**
     * Process transaction event.
     *
     * @param pEvent the event
     * @throws OceanusException on error
     */
    public void processTransaction(final MoneyWiseXAnalysisEvent pEvent) throws OceanusException {
        /* Obtain the analyser for the transaction */
        final MoneyWiseTransaction myTrans = pEvent.getTransaction();
        final MoneyWiseTransCategoryClass myClass = myTrans.getCategoryClass();
        final MoneyWiseZAnalyseTransCategoryCtl myAnalyser = theAnalysisMap.get(myClass);

        /* Handle missing analyser */
        if (myAnalyser == null) {
            throw new MoneyWiseLogicException("Unexpected transaction class:" + myClass);
        }

        /* Invoke the analyser */
        myAnalyser.processTransaction(myTrans);
    }

    @Override
    public void registerAnalyser(final MoneyWiseTransCategoryClass pTransClass,
                                 final MoneyWiseZAnalyseTransCategoryCtl pAnalyser) {
        theAnalysisMap.put(pTransClass, pAnalyser);
    }

    /**
     * Build the analysis map.
     */
    private void buildAnalysisMap() {

    }

    @Override
    public MoneyWiseXAnalysisAccountBucket<?> getAccountBucket(final MoneyWiseAssetBase pAsset) {
        return switch (pAsset.getAssetType()) {
            case DEPOSIT -> theAnalysis.getDeposits().getBucket((MoneyWiseDeposit) pAsset);
            case CASH -> theAnalysis.getCash().getBucket((MoneyWiseCash) pAsset);
            case LOAN -> theAnalysis.getLoans().getBucket((MoneyWiseLoan) pAsset);
            case PORTFOLIO -> theAnalysis.getPortfolios().getCashBucket((MoneyWisePortfolio) pAsset);
            default -> throw new IllegalArgumentException();
        };
    }
}
