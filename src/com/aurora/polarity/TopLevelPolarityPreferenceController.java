/*
 * SPDX-FileCopyrightText: Aurora AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

package com.aurora.polarity;

import android.content.Context;

import com.android.settings.core.BasePreferenceController;

/** Shows the Polarity entry on the Settings homepage. */
public class TopLevelPolarityPreferenceController extends BasePreferenceController {

    public TopLevelPolarityPreferenceController(Context context, String preferenceKey) {
        super(context, preferenceKey);
    }

    @Override
    public int getAvailabilityStatus() {
        return AVAILABLE;
    }
}
