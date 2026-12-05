package com.google.android.gms.auth.account;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.internal.h;
import com.google.android.gms.common.internal.s;
import com.google.android.gms.internal.auth.zzam;
import com.google.android.gms.internal.auth.zzbe;
import com.google.android.gms.internal.p000authapi.zbd;
import com.google.android.gms.internal.p001authapiphone.zzw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.gms.common.api.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20349a;

    @Override // com.google.android.gms.common.api.a
    public g buildClient(Context context, Looper looper, h hVar, Object obj, l lVar, m mVar) {
        switch (this.f20349a) {
            case 0:
                return new zzam(context, looper, hVar, lVar, mVar);
            case 1:
            case 4:
            case 5:
            case 6:
            default:
                return super.buildClient(context, looper, hVar, obj, lVar, mVar);
            case 2:
                return new zbd(context, looper, hVar, (com.google.android.gms.auth.api.d) obj, lVar, mVar);
            case 3:
                return new com.google.android.gms.auth.api.signin.internal.d(context, looper, hVar, (GoogleSignInOptions) obj, lVar, mVar);
            case 7:
                hVar.getClass();
                Integer num = hVar.f20763g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new com.google.android.gms.signin.internal.a(context, looper, hVar, bundle, lVar, mVar);
            case 8:
                throw androidx.camera.camera2.internal.l.f(obj);
        }
    }

    @Override // com.google.android.gms.common.api.f
    public List getImpliedScopes(Object obj) {
        switch (this.f20349a) {
            case 3:
                GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
                return googleSignInOptions == null ? Collections.EMPTY_LIST : new ArrayList(googleSignInOptions.b);
            default:
                return super.getImpliedScopes(obj);
        }
    }

    @Override // com.google.android.gms.common.api.a
    public g buildClient(Context context, Looper looper, h hVar, Object obj, com.google.android.gms.common.api.internal.g gVar, p pVar) {
        switch (this.f20349a) {
            case 1:
                return new zzw(context, looper, hVar, gVar, pVar);
            case 2:
            case 3:
            default:
                return super.buildClient(context, looper, hVar, obj, gVar, pVar);
            case 4:
                return new zzbe(context, looper, hVar, (com.google.android.gms.auth.api.c) obj, gVar, pVar);
            case 5:
                return new com.google.android.gms.common.internal.service.c(context, looper, hVar, (s) obj, gVar, pVar);
            case 6:
                return new com.google.android.gms.common.moduleinstall.internal.d(context, looper, 308, hVar, gVar, pVar);
        }
    }
}
