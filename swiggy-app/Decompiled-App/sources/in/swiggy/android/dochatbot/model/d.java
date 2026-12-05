package in.swiggy.android.dochatbot.model;

import defpackage.w;
import in.swiggy.android.composer.feature.referral.ui.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45537a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f45538c;

    public d(String str, String str2, e0 e0Var) {
        str.getClass();
        str2.getClass();
        this.f45537a = str;
        this.b = str2;
        this.f45538c = e0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return Intrinsics.e(this.f45537a, dVar.f45537a) && Intrinsics.e(this.b, dVar.b) && this.f45538c == dVar.f45538c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f45538c.hashCode() + w.b(this.f45537a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BotPromptSuggestionItem(text=", this.f45537a, ", promptDeeplink=", this.b, ", onClick=");
        sbW.append(this.f45538c);
        sbW.append(")");
        return sbW.toString();
    }
}
