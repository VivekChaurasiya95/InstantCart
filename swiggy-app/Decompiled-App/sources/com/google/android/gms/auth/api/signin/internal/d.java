package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.internal.p000authapi.zbas;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.gms.common.internal.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GoogleSignInOptions f20518a;

    public d(Context context, Looper looper, com.google.android.gms.common.internal.h hVar, GoogleSignInOptions googleSignInOptions, l lVar, m mVar) {
        com.google.android.gms.auth.api.signin.b bVar;
        super(context, looper, 91, hVar, lVar, mVar);
        Set<Scope> set = hVar.b;
        if (googleSignInOptions != null) {
            bVar = new com.google.android.gms.auth.api.signin.b();
            bVar.f20488a = new HashSet();
            bVar.f20494h = new HashMap();
            bVar.f20488a = new HashSet(googleSignInOptions.b);
            bVar.b = googleSignInOptions.f20479e;
            bVar.f20489c = googleSignInOptions.f20480f;
            bVar.f20490d = googleSignInOptions.f20478d;
            bVar.f20491e = googleSignInOptions.f20481g;
            bVar.f20492f = googleSignInOptions.f20477c;
            bVar.f20493g = googleSignInOptions.f20482h;
            bVar.f20494h = GoogleSignInOptions.x1(googleSignInOptions.f20483i);
            bVar.f20495i = googleSignInOptions.f20484j;
        } else {
            bVar = new com.google.android.gms.auth.api.signin.b();
            bVar.f20488a = new HashSet();
            bVar.f20494h = new HashMap();
        }
        bVar.f20495i = zbas.zba();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = bVar.f20488a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = bVar.f20488a;
        if (hashSet2.contains(GoogleSignInOptions.n)) {
            Scope scope2 = GoogleSignInOptions.f20475m;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (bVar.f20490d && (bVar.f20492f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.f20474l);
        }
        this.f20518a = new GoogleSignInOptions(3, new ArrayList(hashSet2), bVar.f20492f, bVar.f20490d, bVar.b, bVar.f20489c, bVar.f20491e, bVar.f20493g, bVar.f20494h, bVar.f20495i);
    }

    @Override // com.google.android.gms.common.internal.f
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.f
    public final Intent getSignInIntent() {
        Context context = getContext();
        g.f20521a.a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), this.f20518a);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(PaymentConstants.Category.CONFIG, signInConfiguration);
        intent.putExtra(PaymentConstants.Category.CONFIG, bundle);
        return intent;
    }

    @Override // com.google.android.gms.common.internal.f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.f
    public final boolean providesSignIn() {
        return true;
    }
}
