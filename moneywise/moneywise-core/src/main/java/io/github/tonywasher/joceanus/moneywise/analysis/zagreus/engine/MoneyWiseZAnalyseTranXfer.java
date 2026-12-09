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

import io.github.tonywasher.joceanus.moneywise.analysis.zagreus.engine.MoneyWiseZAnalyseEngine.MoneyWiseZAnalyseTransAnalyserCtl;
import io.github.tonywasher.joceanus.moneywise.analysis.zagreus.engine.MoneyWiseZAnalyseEngine.MoneyWiseZAnalyseTransCategoryCtl;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseAssetType;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseTransAsset;
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseTransaction;
import io.github.tonywasher.joceanus.moneywise.data.statics.MoneyWiseTransCategoryClass;

/**
 * Transfer Transaction analyser.
 */
public class MoneyWiseZAnalyseTranXfer
        implements MoneyWiseZAnalyseTransCategoryCtl {
    /**
     * Constructor.
     *
     * @param pAnalyser the analyser
     */
    MoneyWiseZAnalyseTranXfer(final MoneyWiseZAnalyseTransAnalyserCtl pAnalyser) {
        pAnalyser.registerAnalyser(MoneyWiseTransCategoryClass.TRANSFER, this);
    }

    @Override
    public void processTransaction(MoneyWiseTransaction pTrans) {
        /* Split out standard transfers */
        if (isBetweenValuedAsset(pTrans)) {
            processStandardXfer(pTrans);

            /* Split out autoExpense */
        } else if (isToFromAutoExpense(pTrans)) {
            processAutoExpense(pTrans);
        }
    }

    /**
     * process standard transfer.
     *
     * @param pTrans the transaction
     */
    private void processStandardXfer(final MoneyWiseTransaction pTrans) {
    }

    /**
     * process autoExpense.
     *
     * @param pTrans the transaction
     */
    private void processAutoExpense(final MoneyWiseTransaction pTrans) {
    }

    /**
     * is the transfer between valuedAssets?
     *
     * @param pTrans the account
     * @return true/false
     */
    private boolean isBetweenValuedAsset(final MoneyWiseTransaction pTrans) {
        return isValuedAsset(pTrans.getAccount())
                && isValuedAsset(pTrans.getPartner());
    }

    /**
     * is the transfer to/from autoExpense?
     *
     * @param pTrans the account
     * @return true/false
     */
    private boolean isToFromAutoExpense(final MoneyWiseTransaction pTrans) {
        return isAutoExpense(pTrans.getAccount())
                && isAutoExpense(pTrans.getPartner());
    }

    /**
     * is the account a valuedAsset?
     *
     * @param pAccount the account
     * @return true/false
     */
    private boolean isValuedAsset(final MoneyWiseTransAsset pAccount) {
        return switch (pAccount.getAssetType()) {
            case DEPOSIT, LOAN, CASH, PORTFOLIO -> true;
            default -> false;
        };
    }

    /**
     * is the account an autoExpense?
     *
     * @param pAccount the account
     * @return true/false
     */
    private boolean isAutoExpense(final MoneyWiseTransAsset pAccount) {
        return pAccount.getAssetType() == MoneyWiseAssetType.AUTOEXPENSE;
    }
}
