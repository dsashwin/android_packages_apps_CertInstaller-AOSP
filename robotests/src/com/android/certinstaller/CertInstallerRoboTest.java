/*
 * Copyright (C) 2020 The Android Open Source Project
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

import static com.google.common.truth.Truth.assertThat;

import android.content.Context;
import android.content.Intent;
import android.security.Credentials;
import android.security.KeyChain;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;

@RunWith(RobolectricTestRunner.class)
public final class CertInstallerRoboTest {

    private Context mContext;

    @Before
    public void setUp() {
        mContext = RuntimeEnvironment.application.getApplicationContext();
    }

    /**
     * EXTRA_CERTIFICATE_USAGE equals CERTIFICATE_USAGE_WIFI,
     * mUid should equal Process.WIFI_UID = 1010
     */
    @Test
    public void testIntentUsageEqualWifiPass() throws Exception {
        Intent intent = new Intent(mContext, CertInstaller.class);
        intent.putExtra(KeyChain.EXTRA_NAME, "name");
        intent.putExtra(Credentials.EXTRA_INSTALL_AS_UID, -2);
        intent.putExtra("key", new byte[1]);
        intent.putExtra(Intent.EXTRA_REFERRER, "referrer");
        intent.putExtra(Credentials.EXTRA_CERTIFICATE_USAGE, "wifi");

        ActivityController<CertInstaller> controller = Robolectric.buildActivity(CertInstaller.class, intent);

        CertInstaller activity = controller
                .create()
                .start()
                .resume()
                .visible()
                .get();
        CredentialHelper helper = activity.getCredentials();


        assertThat(helper.getUid()).isEqualTo(1010);
        assertThat(helper.getName()).isEqualTo("name");
        assertThat(helper.getData("key")).hasLength(1);
        assertThat(helper.getReferrer()).isEqualTo("referrer");
        assertThat(helper.getCertUsageSelected()).isEqualTo("wifi");
    }

    /**
     * EXTRA_CERTIFICATE_USAGE does not equal CERTIFICATE_USAGE_WIFI,
     * mUid should equal KeyStore.UID_SELF = -1
     */
    @Test
    public void testIntentUsageNotNullPass() throws Exception {
        Intent intent = new Intent(mContext, CertInstaller.class);
        intent.putExtra(KeyChain.EXTRA_NAME, "name");
        intent.putExtra(Credentials.EXTRA_INSTALL_AS_UID, -2);
        intent.putExtra("key", new byte[1]);
        intent.putExtra(Intent.EXTRA_REFERRER, "referrer");
        intent.putExtra(Credentials.EXTRA_CERTIFICATE_USAGE, "usage");

        ActivityController<CertInstaller> controller = Robolectric.buildActivity(CertInstaller.class, intent);

        CertInstaller activity = controller
                .create()
                .start()
                .resume()
                .visible()
                .get();
        CredentialHelper helper = activity.getCredentials();


        assertThat(helper.getUid()).isEqualTo(-1);
        assertThat(helper.getName()).isEqualTo("name");
        assertThat(helper.getData("key")).hasLength(1);
        assertThat(helper.getReferrer()).isEqualTo("referrer");
        assertThat(helper.getCertUsageSelected()).isEqualTo("usage");
    }

    @Test
    public void testIntentUsageNullPass() throws Exception {
        Intent intent = new Intent(mContext, CertInstaller.class);
        intent.putExtra(KeyChain.EXTRA_NAME, "name");
        intent.putExtra(Credentials.EXTRA_INSTALL_AS_UID, -2);
        intent.putExtra("key", new byte[1]);
        intent.putExtra(Intent.EXTRA_REFERRER, "referrer");

        ActivityController<CertInstaller> controller = Robolectric.buildActivity(CertInstaller.class, intent);

        CertInstaller activity = controller
                .create()
                .start()
                .resume()
                .visible()
                .get();
        CredentialHelper helper = activity.getCredentials();

        assertThat(helper.getUid()).isEqualTo(-2);
        assertThat(helper.getName()).isEqualTo("name");
        assertThat(helper.getData("key")).hasLength(1);
        assertThat(helper.getReferrer()).isEqualTo("referrer");
    }

    @Test
    public void testIntentNullPass() throws Exception {
        Intent intent = new Intent(mContext, CertInstaller.class);
        ActivityController<CertInstaller> controller = Robolectric.buildActivity(CertInstaller.class, intent);

        CertInstaller activity = controller
                .create()
                .start()
                .resume()
                .visible()
                .get();
        CredentialHelper helper = activity.getCredentials();
        assertThat(!helper.containsAnyRawData()).isTrue();
    }

}