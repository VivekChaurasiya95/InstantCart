package androidx.core.app;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f9640e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f9641f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e1 f9642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f9643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f9644i;

    public n0(e1 e1Var) {
        if (TextUtils.isEmpty(e1Var.f9609a)) {
            com.google.gson.internal.c.t("User's name must not be empty.");
            throw null;
        }
        this.f9642g = e1Var;
    }

    @Override // androidx.core.app.s0
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.f9642g.f9609a);
        bundle.putBundle("android.messagingStyleUser", this.f9642g.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f9643h);
        if (this.f9643h != null && this.f9644i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f9643h);
        }
        ArrayList arrayList = this.f9640e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", m0.a(arrayList));
        }
        ArrayList arrayList2 = this.f9641f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", m0.a(arrayList2));
        }
        Boolean bool = this.f9644i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // androidx.core.app.s0
    public final void b(androidx.camera.camera2.internal.concurrent.a aVar) {
        Notification.MessagingStyle messagingStyleB;
        z zVar = this.f9665a;
        boolean zBooleanValue = false;
        if (zVar == null || zVar.f9689a.getApplicationInfo().targetSdkVersion >= 28 || this.f9644i != null) {
            Boolean bool = this.f9644i;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } else if (this.f9643h != null) {
            zBooleanValue = true;
        }
        this.f9644i = Boolean.valueOf(zBooleanValue);
        int i2 = Build.VERSION.SDK_INT;
        e1 e1Var = this.f9642g;
        if (i2 >= 28) {
            e1Var.getClass();
            messagingStyleB = j0.a(t0.d(e1Var));
        } else {
            messagingStyleB = h0.b(e1Var.f9609a);
        }
        Iterator it = this.f9640e.iterator();
        while (it.hasNext()) {
            h0.a(messagingStyleB, ((m0) it.next()).c());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Iterator it2 = this.f9641f.iterator();
            while (it2.hasNext()) {
                i0.a(messagingStyleB, ((m0) it2.next()).c());
            }
        }
        if (this.f9644i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            h0.c(messagingStyleB, this.f9643h);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            j0.b(messagingStyleB, this.f9644i.booleanValue());
        }
        messagingStyleB.setBuilder((Notification.Builder) aVar.f1042d);
    }

    @Override // androidx.core.app.s0
    public final String d() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // androidx.core.app.s0
    public final void e(Bundle bundle) {
        super.e(bundle);
        ArrayList arrayList = this.f9640e;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.f9642g = e1.a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            String string = bundle.getString("android.selfDisplayName");
            e1 e1Var = new e1();
            e1Var.f9609a = string;
            e1Var.b = null;
            e1Var.f9610c = null;
            e1Var.f9611d = null;
            e1Var.f9612e = false;
            e1Var.f9613f = false;
            this.f9642g = e1Var;
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.f9643h = charSequence;
        if (charSequence == null) {
            this.f9643h = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(m0.b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.f9641f.addAll(m0.b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.f9644i = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }

    public n0() {
    }
}
