package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e1 f9601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f9602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f9603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PendingIntent f9604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f9606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f9607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IconCompat f9608m;
    public CharSequence n;

    @Override // androidx.core.app.s0
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt("android.callType", this.f9600e);
        bundle.putBoolean("android.callIsVideo", this.f9605j);
        e1 e1Var = this.f9601f;
        if (e1Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("android.callPerson", c0.b(t0.d(e1Var)));
            } else {
                bundle.putParcelable("android.callPersonCompat", e1Var.b());
            }
        }
        IconCompat iconCompat = this.f9608m;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", b0.a(iconCompat.i(this.f9665a.f9689a)));
        }
        bundle.putCharSequence("android.verificationText", this.n);
        bundle.putParcelable("android.answerIntent", this.f9602g);
        bundle.putParcelable("android.declineIntent", this.f9603h);
        bundle.putParcelable("android.hangUpIntent", this.f9604i);
        Integer num = this.f9606k;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.f9607l;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // androidx.core.app.s0
    public final void b(androidx.camera.camera2.internal.concurrent.a aVar) {
        Notification.Builder builder = (Notification.Builder) aVar.f1042d;
        int i2 = Build.VERSION.SDK_INT;
        String string = null;
        callStyleA = null;
        Notification.CallStyle callStyleA = null;
        if (i2 < 31) {
            e1 e1Var = this.f9601f;
            builder.setContentTitle(e1Var != null ? e1Var.f9609a : null);
            Bundle bundle = this.f9665a.u;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.f9665a.u.getCharSequence("android.text");
            if (charSequence == null) {
                int i3 = this.f9600e;
                if (i3 == 1) {
                    string = this.f9665a.f9689a.getResources().getString(androidx.core.f.call_notification_incoming_text);
                } else if (i3 == 2) {
                    string = this.f9665a.f9689a.getResources().getString(androidx.core.f.call_notification_ongoing_text);
                } else if (i3 == 3) {
                    string = this.f9665a.f9689a.getResources().getString(androidx.core.f.call_notification_screening_text);
                }
                charSequence = string;
            }
            builder.setContentText(charSequence);
            e1 e1Var2 = this.f9601f;
            if (e1Var2 != null) {
                IconCompat iconCompat = e1Var2.b;
                if (iconCompat != null) {
                    b0.b(builder, iconCompat.i(this.f9665a.f9689a));
                }
                e1 e1Var3 = this.f9601f;
                if (i2 >= 28) {
                    e1Var3.getClass();
                    c0.a(builder, t0.d(e1Var3));
                } else {
                    a0.a(builder, e1Var3.f9610c);
                }
            }
            a0.b(builder, "call");
            return;
        }
        int i4 = this.f9600e;
        if (i4 == 1) {
            e1 e1Var4 = this.f9601f;
            e1Var4.getClass();
            callStyleA = d0.a(t0.d(e1Var4), this.f9603h, this.f9602g);
        } else if (i4 == 2) {
            e1 e1Var5 = this.f9601f;
            e1Var5.getClass();
            callStyleA = d0.b(t0.d(e1Var5), this.f9604i);
        } else if (i4 == 3) {
            e1 e1Var6 = this.f9601f;
            e1Var6.getClass();
            callStyleA = d0.c(t0.d(e1Var6), this.f9604i, this.f9602g);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f9600e));
        }
        if (callStyleA != null) {
            callStyleA.setBuilder(builder);
            Integer num = this.f9606k;
            if (num != null) {
                d0.d(callStyleA, num.intValue());
            }
            Integer num2 = this.f9607l;
            if (num2 != null) {
                d0.e(callStyleA, num2.intValue());
            }
            d0.h(callStyleA, this.n);
            IconCompat iconCompat2 = this.f9608m;
            if (iconCompat2 != null) {
                d0.g(callStyleA, iconCompat2.i(this.f9665a.f9689a));
            }
            d0.f(callStyleA, this.f9605j);
        }
    }

    @Override // androidx.core.app.s0
    public final String d() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // androidx.core.app.s0
    public final void e(Bundle bundle) {
        super.e(bundle);
        this.f9600e = bundle.getInt("android.callType");
        this.f9605j = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f9601f = t0.b((Person) bundle.getParcelable("android.callPerson"));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f9601f = e1.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.f9608m = IconCompat.b((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.f9608m = IconCompat.a(bundle.getBundle("android.verificationIconCompat"));
        }
        this.n = bundle.getCharSequence("android.verificationText");
        this.f9602g = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f9603h = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f9604i = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.f9606k = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.f9607l = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }

    public final t f(int i2, int i3, Integer num, int i4, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(this.f9665a.f9689a.getColor(i4));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.f9665a.f9689a.getResources().getString(i3));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = this.f9665a.f9689a;
        PorterDuff.Mode mode = IconCompat.f9755k;
        context.getClass();
        t tVarA = new androidx.camera.camera2.interop.c(IconCompat.e(context.getResources(), context.getPackageName(), i2), spannableStringBuilder, pendingIntent).a();
        tVarA.f9668a.putBoolean("key_action_priority", true);
        return tVarA;
    }
}
