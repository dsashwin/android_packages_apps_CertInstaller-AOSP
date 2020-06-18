/*
 * Copyright (C) 2009 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.certinstaller;

import com.android.certinstaller.CertInstaller;
import com.android.certinstaller.CredentialHelper;

import android.content.Intent;
import android.os.Bundle;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import static com.google.common.truth.Truth.assertThat;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(constants = BuildConfig.class, sdk = 21)

public final class CertInstallerRoboTest {

    @Mock
    private Bundle bundle;

    @Test
    public void testIntentSuccessPass()  {
        private Intent intent = new Intent();
        private CredentialHelper helper;
        setUpBundle();
        intent.putExtras(bundle);
        helper = createCredentialHelper(intent);
        assertThat(helper.getInstallAsUid()).isEqualTo(-2);
    }

    @Test
    public void testIntentNullPass() {
        private Intent intent = new Intent();
        private CredentialHelper helper = createCredentialHelper(intent);
        //no bundle = exception or null?
        assertTrue(!helper.containsAnyRawData());
    }

    @Test
    public void testIntentFailedPass()  {
        private Intent intent = new Intent();
        private CredentialHelper helper;
        setUpBundle();
        intent.putExtras(bundle);
        //this should fail since unsure what would throw exception
        helper = createCredentialHelper(intent);
        assertTrue(!helper.containsAnyRawData());
    }

    private void setUpBundle() {
        bundle = new Bundle();
        bundle.putString(KeyChain.EXTRA_NAME, "name");
        bundle.putInt(Credentials.EXTRA_INSTALL_AS_UID, -2);
        bundle.putByteArray(null);
    }
}