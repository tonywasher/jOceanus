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
import io.github.tonywasher.joceanus.moneywise.data.basic.MoneyWiseTransaction;
import io.github.tonywasher.joceanus.moneywise.data.statics.MoneyWiseTransCategoryClass;

/**
 * Expense Transaction analyser.
 */
public class MoneyWiseZAnalyseTranExpense
        implements MoneyWiseZAnalyseTransCategoryCtl {
    /**
     * Constructor.
     *
     * @param pAnalyser the analyser
     */
    MoneyWiseZAnalyseTranExpense(final MoneyWiseZAnalyseTransAnalyserCtl pAnalyser) {
        pAnalyser.registerAnalyser(MoneyWiseTransCategoryClass.EXPENSE, this);
    }

    @Override
    public void processTransaction(MoneyWiseTransaction pTrans) {

    }
}
