package com.facebook.applinks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.w;
import com.bumptech.glide.d;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.f;
import com.google.android.gms.cloudmessaging.k;
import com.google.android.gms.cloudmessaging.l;
import com.google.android.gms.tasks.q;
import com.google.firebase.messaging.Constants;
import in.swiggy.android.mvvm.viewmodels.y;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16236a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16238d;

    public /* synthetic */ a(Context context, Object obj, Object obj2, int i2) {
        this.f16236a = i2;
        this.b = context;
        this.f16237c = obj;
        this.f16238d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        q qVarJ;
        switch (this.f16236a) {
            case 0:
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                    return;
                }
                try {
                    c.a(this.b, (String) this.f16237c, (y) this.f16238d);
                    return;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                    return;
                }
            default:
                CloudMessage cloudMessage = (CloudMessage) this.f16237c;
                Intent intent = cloudMessage.f20525a;
                String stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MSGID);
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MSGID_SERVER);
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    qVarJ = d.J(null);
                } else {
                    Bundle bundle = new Bundle();
                    Intent intent2 = cloudMessage.f20525a;
                    String stringExtra2 = intent2.getStringExtra(Constants.MessagePayloadKeys.MSGID);
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra(Constants.MessagePayloadKeys.MSGID_SERVER);
                    }
                    bundle.putString(Constants.MessagePayloadKeys.MSGID, stringExtra2);
                    Intent intent3 = cloudMessage.f20525a;
                    Integer numValueOf = intent3.hasExtra(Constants.MessagePayloadKeys.PRODUCT_ID) ? Integer.valueOf(intent3.getIntExtra(Constants.MessagePayloadKeys.PRODUCT_ID, 0)) : null;
                    if (numValueOf != null) {
                        bundle.putInt(Constants.MessagePayloadKeys.PRODUCT_ID, numValueOf.intValue());
                    }
                    Context context = this.b;
                    bundle.putBoolean("supports_message_handled", true);
                    l lVarI = l.i(context);
                    synchronized (lVarI) {
                        i2 = lVarI.b;
                        lVarI.b = i2 + 1;
                    }
                    qVarJ = lVarI.j(new k(i2, 2, bundle, 0));
                }
                qVarJ.b(f.b, new w((CountDownLatch) this.f16238d));
                return;
        }
    }
}
