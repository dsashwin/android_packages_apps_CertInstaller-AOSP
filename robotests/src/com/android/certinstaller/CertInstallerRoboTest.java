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
import org.junit.Before;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.mockito.Mock;
import org.robolectric.annotation.Config;
import android.security.Credentials;
import android.security.KeyChain;
import static com.google.common.truth.Truth.assertThat;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
//@Config(constants = BuildConfig.class, sdk = 21)

public final class CertInstallerRoboTest {

    @Mock
    private Bundle bundle;
    @Mock
    private ActivityController<CertInstaller> controller;
    @Mock
    private CertInstaller activity;
    @Mock
    private Intent intent;

    @Before
    public void setUp() {
        // controller = Robolectric.buildActivity(CertInstaller.class); and then .newIntent(intent) ..
        intent = new Intent(RuntimeEnvironment.application.getApplicationContext(),
                CertInstaller.class);
    }

    @Test
    public void testIntentSuccessPass() throws Exception {

        setUpBundle();
        intent.putExtras(bundle);

        controller = Robolectric.buildActivity(CertInstaller.class, intent);

        activity = controller
                .create()
                .start()
                .resume()
                .visible()
                .get();
        CredentialHelper helper = activity.getCredentials();

        assertThat(helper.getInstallAsUid()).isEqualTo(-2);
        assertThat(helper.getName()).isEqualTo("name");
        assertThat(helper.getData("key")).isNull();
    }

    @Test
    public void testIntentNullPass() throws Exception {
        controller = Robolectric.buildActivity(CertInstaller.class, intent);

        activity = controller
                .create()
                .start()
                .resume()
                .visible()
                .get();
        CredentialHelper helper = activity.getCredentials();

        assertTrue(!helper.containsAnyRawData());
    }

    @Test
    public void testIntentFailedPass() throws Exception  {
        setUpBundle();
        intent.putExtras(bundle);
        //this should fail since unsure what would throw exception
        controller = Robolectric.buildActivity(CertInstaller.class, intent);

        activity = controller
                .create()
                .start()
                .resume()
                .visible()
                .get();
        CredentialHelper helper = activity.getCredentials();

        assertTrue(!helper.containsAnyRawData());
    }

    private void setUpBundle() {
        bundle = new Bundle();
        bundle.putString(KeyChain.EXTRA_NAME, "name");
        bundle.putInt(Credentials.EXTRA_INSTALL_AS_UID, -2);
        bundle.putByteArray("key", new byte[1]);
    }
}