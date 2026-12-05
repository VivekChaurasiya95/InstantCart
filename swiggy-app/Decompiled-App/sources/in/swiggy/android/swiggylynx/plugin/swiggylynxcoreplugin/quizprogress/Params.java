package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress;

import androidx.compose.ui.unit.a;
import defpackage.w;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/quizprogress/Params;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Params {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65805a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f65808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f65809f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/quizprogress/Params$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/quizprogress/Params;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return Params$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Params(int i2, String str, String str2, String str3, String str4, Boolean bool, l lVar) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, Params$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65805a = str;
        this.b = str2;
        this.f65806c = str3;
        this.f65807d = str4;
        this.f65808e = bool;
        if ((i2 & 32) == 0) {
            this.f65809f = new z(new HashMap());
        } else {
            this.f65809f = lVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Params)) {
            return false;
        }
        Params params = (Params) obj;
        return Intrinsics.e(this.f65805a, params.f65805a) && Intrinsics.e(this.b, params.b) && Intrinsics.e(this.f65806c, params.f65806c) && Intrinsics.e(this.f65807d, params.f65807d) && Intrinsics.e(this.f65808e, params.f65808e) && Intrinsics.e(this.f65809f, params.f65809f);
    }

    public final int hashCode() {
        String str = this.f65805a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65806c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65807d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f65808e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        l lVar = this.f65809f;
        return iHashCode5 + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Params(attemptedQuestions=", this.f65805a, ", totalQuestions=", this.b, ", quizName=");
        a.z(sbW, this.f65806c, ", flowType=", this.f65807d, ", appNavigationEnabled=");
        sbW.append(this.f65808e);
        sbW.append(", metaData=");
        sbW.append(this.f65809f);
        sbW.append(")");
        return sbW.toString();
    }
}
