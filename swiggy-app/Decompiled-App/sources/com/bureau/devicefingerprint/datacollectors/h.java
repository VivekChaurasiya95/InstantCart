package com.bureau.devicefingerprint.datacollectors;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f15734a;
    public final Context b;

    public h(ContentResolver contentResolver, Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-11946154644867L);
        contentResolver.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-12014874121603L);
        context.getClass();
        this.f15734a = contentResolver;
        this.b = context;
    }

    public final String a() {
        return h(Deobfuscator$devicefingerprint$Release.getString(-13122975683971L));
    }

    public final String b() {
        return f(Deobfuscator$devicefingerprint$Release.getString(-12693478954371L));
    }

    public final String c() {
        return h(Deobfuscator$devicefingerprint$Release.getString(-13509522740611L));
    }

    public final String d() {
        return g(Deobfuscator$devicefingerprint$Release.getString(-12843802809731L));
    }

    public final String e() {
        return h(Deobfuscator$devicefingerprint$Release.getString(-13174515291523L));
    }

    public final String f(String str) {
        String string = Deobfuscator$devicefingerprint$Release.getString(-13556767380867L);
        try {
            String string2 = Settings.Global.getString(this.f15734a, str);
            if (string2 == null) {
                return Deobfuscator$devicefingerprint$Release.getString(-13561062348163L);
            }
            Deobfuscator$devicefingerprint$Release.getString(-13565357315459L);
            return string2;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public final String g(String str) {
        String string = Deobfuscator$devicefingerprint$Release.getString(-13784400647555L);
        try {
            String string2 = Settings.Secure.getString(this.f15734a, str);
            if (string2 == null) {
                return Deobfuscator$devicefingerprint$Release.getString(-13788695614851L);
            }
            Deobfuscator$devicefingerprint$Release.getString(-13792990582147L);
            return string2;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public final String h(String str) {
        String string = Deobfuscator$devicefingerprint$Release.getString(-14012033914243L);
        try {
            String string2 = Settings.System.getString(this.f15734a, str);
            if (string2 == null) {
                return Deobfuscator$devicefingerprint$Release.getString(-14016328881539L);
            }
            Deobfuscator$devicefingerprint$Release.getString(-14020623848835L);
            return string2;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public final String i() {
        return h(Deobfuscator$devicefingerprint$Release.getString(-13260414637443L));
    }

    public final String j() {
        return Build.VERSION.SDK_INT >= 28 ? g(Deobfuscator$devicefingerprint$Release.getString(-12933997122947L)) : Deobfuscator$devicefingerprint$Release.getString(-13007011566979L);
    }

    public final String k() {
        return h(Deobfuscator$devicefingerprint$Release.getString(-13307659277699L));
    }

    public final String l() {
        return h(Deobfuscator$devicefingerprint$Release.getString(-13445098231171L));
    }

    public final String m() {
        return h(Deobfuscator$devicefingerprint$Release.getString(-13389263656323L));
    }

    public final String n() {
        return g(Deobfuscator$devicefingerprint$Release.getString(-13011306534275L));
    }

    public final String o() {
        return f(Deobfuscator$devicefingerprint$Release.getString(-12478730589571L));
    }

    public final String p() {
        return f(Deobfuscator$devicefingerprint$Release.getString(-12594694706563L));
    }
}
