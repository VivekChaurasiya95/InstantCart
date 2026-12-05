package in.swiggy.android.feature.featureFlags.v2.validation;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48763a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JsonIssueType f48764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Exception f48767f;

    public b(String str, String str2, JsonIssueType jsonIssueType, String str3, String str4, Exception exc) {
        str.getClass();
        jsonIssueType.getClass();
        str4.getClass();
        this.f48763a = str;
        this.b = str2;
        this.f48764c = jsonIssueType;
        this.f48765d = str3;
        this.f48766e = str4;
        this.f48767f = exc;
    }

    public final JsonIssueType a() {
        return this.f48764c;
    }

    public final String b() {
        return this.f48763a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f48763a, bVar.f48763a) && Intrinsics.e(this.b, bVar.b) && this.f48764c == bVar.f48764c && Intrinsics.e(this.f48765d, bVar.f48765d) && Intrinsics.e(this.f48766e, bVar.f48766e) && Intrinsics.e(this.f48767f, bVar.f48767f);
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.f48764c.hashCode() + w.b(this.f48763a.hashCode() * 31, 31, this.b)) * 31, 31, this.f48765d), 31, this.f48766e);
        Exception exc = this.f48767f;
        return iB + (exc == null ? 0 : exc.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("JsonValidationIssue(key=", this.f48763a, ", value=", this.b, ", issueType=");
        sbW.append(this.f48764c);
        sbW.append(", description=");
        sbW.append(this.f48765d);
        sbW.append(", source=");
        sbW.append(this.f48766e);
        sbW.append(", exception=");
        sbW.append(this.f48767f);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ b(String str, String str2, JsonIssueType jsonIssueType, String str3, String str4) {
        this(str, str2, jsonIssueType, str3, str4, null);
    }
}
