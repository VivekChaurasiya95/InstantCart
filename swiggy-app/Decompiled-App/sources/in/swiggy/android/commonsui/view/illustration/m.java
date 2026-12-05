package in.swiggy.android.commonsui.view.illustration;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f32851f = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new g(2))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32852a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f32855e;

    public /* synthetic */ m(int i2, String str, String str2, String str3, String str4, List list) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, k.f32850a.getDescriptor());
            throw null;
        }
        this.f32852a = str;
        this.b = str2;
        this.f32853c = str3;
        this.f32854d = str4;
        this.f32855e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f32852a, mVar.f32852a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f32853c, mVar.f32853c) && Intrinsics.e(this.f32854d, mVar.f32854d) && Intrinsics.e(this.f32855e, mVar.f32855e);
    }

    public final int hashCode() {
        String str = this.f32852a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f32853c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f32854d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.f32855e;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ErrorTemplateData(key=", this.f32852a, ", title=", this.b, ", message=");
        androidx.compose.ui.unit.a.z(sbW, this.f32853c, ", creativeId=", this.f32854d, ", actionCtaData=");
        return a1.m(sbW, this.f32855e, ")");
    }

    public m(String str, String str2, String str3, List list, String str4) {
        this.f32852a = str;
        this.b = str2;
        this.f32853c = str3;
        this.f32854d = str4;
        this.f32855e = list;
    }
}
