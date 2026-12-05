package com.google.android.exoplayer2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17876a;
    public final com.moengage.core.internal.utils.a b = new com.moengage.core.internal.utils.a(25);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17877c;

    public k(Context context) {
        this.f17876a = context;
    }

    public void a(Context context, boolean z, com.google.android.exoplayer2.audio.d0 d0Var, Handler handler, b0 b0Var, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.audio.g0(context, this.b, z, handler, b0Var, d0Var));
    }

    public void b(Context context, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.video.spherical.b());
    }

    public void c(Context context, b0 b0Var, Looper looper, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.metadata.d(b0Var, looper));
    }

    public void d(Context context, b0 b0Var, Looper looper, ArrayList arrayList) {
        arrayList.add(new com.google.android.exoplayer2.text.j(b0Var, looper));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    public final e[] e(Handler handler, b0 b0Var, b0 b0Var2, b0 b0Var3, b0 b0Var4) {
        ArrayList arrayList = new ArrayList();
        boolean z = this.f17877c;
        arrayList.add(new com.google.android.exoplayer2.video.h(this.f17876a, this.b, z, handler, b0Var));
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(9);
        com.google.android.exoplayer2.audio.i iVar = com.google.android.exoplayer2.audio.i.f16984c;
        aVar.b = iVar;
        aVar.f73384d = com.google.android.exoplayer2.audio.e0.f16970a;
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        Context context = this.f17876a;
        Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter);
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        if (i2 >= 17) {
            String str = com.google.android.exoplayer2.util.x.f19760c;
            if (("Amazon".equals(str) || "Xiaomi".equals(str)) && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
                iVar = com.google.android.exoplayer2.audio.i.f16985d;
            } else if (i2 < 29 && (com.google.android.exoplayer2.util.x.C(context) || (i2 >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")))) {
                iVar = new com.google.android.exoplayer2.audio.i(com.google.android.exoplayer2.audio.h.a(), 8);
            } else if (intentRegisterReceiver != null && intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 0) {
                iVar = new com.google.android.exoplayer2.audio.i(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
            }
        } else if (i2 < 29) {
            if (intentRegisterReceiver != null) {
                iVar = new com.google.android.exoplayer2.audio.i(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
            }
        } else if (intentRegisterReceiver != null) {
            iVar = new com.google.android.exoplayer2.audio.i(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
        }
        iVar.getClass();
        aVar.b = iVar;
        if (((io.ktor.client.plugins.api.c) aVar.f73383c) == null) {
            aVar.f73383c = new io.ktor.client.plugins.api.c(new com.google.android.exoplayer2.audio.k[0]);
        }
        a(this.f17876a, this.f17877c, new com.google.android.exoplayer2.audio.d0(aVar), handler, b0Var2, arrayList);
        d(context, b0Var3, handler.getLooper(), arrayList);
        c(context, b0Var4, handler.getLooper(), arrayList);
        b(context, arrayList);
        return (e[]) arrayList.toArray(new e[0]);
    }
}
