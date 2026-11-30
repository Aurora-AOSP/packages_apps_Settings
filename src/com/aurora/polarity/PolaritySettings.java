/*
 * SPDX-FileCopyrightText: Aurora AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

package com.aurora.polarity;

import android.app.settings.SettingsEnums;

import com.android.settings.R;
import com.android.settings.dashboard.DashboardFragment;
import com.android.settings.search.BaseSearchIndexProvider;
import com.android.settingslib.search.SearchIndexable;

/** Polarity: the few customisation pages Aurora ships: fonts, spoofing and wallpaper. */
@SearchIndexable
public class PolaritySettings extends DashboardFragment {

    @Override
    protected int getPreferenceScreenResId() {
        return R.xml.polarity_settings;
    }

    @Override
    protected String getLogTag() {
        return "PolaritySettings";
    }

    @Override
    public int getMetricsCategory() {
        return SettingsEnums.PAGE_UNKNOWN;
    }

    public static final BaseSearchIndexProvider SEARCH_INDEX_DATA_PROVIDER =
            new BaseSearchIndexProvider(R.xml.polarity_settings);
}
