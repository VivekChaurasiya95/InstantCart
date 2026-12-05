package androidx.core.app;

import android.app.Notification;
import android.app.Person;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f9635a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e1 f9636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f9637d = new Bundle();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f9639f;

    public m0(CharSequence charSequence, long j2, e1 e1Var) {
        this.f9635a = charSequence;
        this.b = j2;
        this.f9636c = e1Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            m0 m0Var = (m0) arrayList.get(i2);
            e1 e1Var = m0Var.f9636c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = m0Var.f9635a;
            if (charSequence != null) {
                bundle.putCharSequence(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, charSequence);
            }
            bundle.putLong("time", m0Var.b);
            if (e1Var != null) {
                bundle.putCharSequence("sender", e1Var.f9609a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", l0.a(t0.d(e1Var)));
                } else {
                    bundle.putBundle("person", e1Var.b());
                }
            }
            String str = m0Var.f9638e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = m0Var.f9639f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = m0Var.f9637d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i2] = bundle;
        }
        return bundleArr;
    }

    public static ArrayList b(Parcelable[] parcelableArr) {
        e1 e1VarB;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                m0 m0Var = null;
                try {
                    if (bundle.containsKey(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT) && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            e1VarB = e1.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            e1VarB = t0.b((Person) bundle.getParcelable("sender_person"));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            e1 e1Var = new e1();
                            e1Var.f9609a = charSequence;
                            e1Var.b = null;
                            e1Var.f9610c = null;
                            e1Var.f9611d = null;
                            e1Var.f9612e = false;
                            e1Var.f9613f = false;
                            e1VarB = e1Var;
                        } else {
                            e1VarB = null;
                        }
                        m0 m0Var2 = new m0(bundle.getCharSequence(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT), bundle.getLong("time"), e1VarB);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            m0Var2.f9638e = string;
                            m0Var2.f9639f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            m0Var2.f9637d.putAll(bundle.getBundle("extras"));
                        }
                        m0Var = m0Var2;
                    }
                } catch (ClassCastException unused) {
                }
                if (m0Var != null) {
                    arrayList.add(m0Var);
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message messageA;
        int i2 = Build.VERSION.SDK_INT;
        long j2 = this.b;
        e1 e1Var = this.f9636c;
        CharSequence charSequence = this.f9635a;
        if (i2 >= 28) {
            messageA = l0.b(charSequence, j2, e1Var != null ? t0.d(e1Var) : null);
        } else {
            messageA = k0.a(charSequence, j2, e1Var != null ? e1Var.f9609a : null);
        }
        String str = this.f9638e;
        if (str != null) {
            k0.b(messageA, str, this.f9639f);
        }
        return messageA;
    }
}
