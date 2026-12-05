package in.swiggy.android.dish.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0013\u0014R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u0012\u0004\b\f\u0010\b\u001a\u0004\b\u000b\u0010\u0006R \u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u0012\u0004\b\u0010\u0010\b\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/dish/model/g;", "", "", "a", "F", "getExact", "()F", "getExact$annotations", "()V", "exact", "b", "getPrefix", "getPrefix$annotations", "prefix", "c", "getFuzzy", "getFuzzy$annotations", "fuzzy", "Companion", "in/swiggy/android/dish/model/e", "in/swiggy/android/dish/model/f", "dish"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("exact")
    private final float exact;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("prefix")
    private final float prefix;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("fuzzy")
    private final float fuzzy;

    public /* synthetic */ g(float f2, float f3, float f4, int i2) {
        this.exact = (i2 & 1) == 0 ? 1.0f : f2;
        if ((i2 & 2) == 0) {
            this.prefix = 0.3f;
        } else {
            this.prefix = f3;
        }
        if ((i2 & 4) == 0) {
            this.fuzzy = 0.2f;
        } else {
            this.fuzzy = f4;
        }
    }

    public static final /* synthetic */ void b(g gVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || Float.compare(gVar.exact, 1.0f) != 0) {
            bVar.t(serialDescriptor, 0, gVar.exact);
        }
        if (bVar.o(serialDescriptor) || Float.compare(gVar.prefix, 0.3f) != 0) {
            bVar.t(serialDescriptor, 1, gVar.prefix);
        }
        if (!bVar.o(serialDescriptor) && Float.compare(gVar.fuzzy, 0.2f) == 0) {
            return;
        }
        bVar.t(serialDescriptor, 2, gVar.fuzzy);
    }

    public final in.swiggy.localsearch.searchable.f a() {
        return new in.swiggy.localsearch.searchable.f(this.exact, this.prefix, this.fuzzy);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.exact, gVar.exact) == 0 && Float.compare(this.prefix, gVar.prefix) == 0 && Float.compare(this.fuzzy, gVar.fuzzy) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.fuzzy) + a1.c(this.prefix, Float.hashCode(this.exact) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.fuzzy, ")", w.t("SearchTypeWeights(exact=", this.exact, ", prefix=", this.prefix, ", fuzzy="));
    }

    public g() {
        this(0);
    }

    public g(int i2) {
        this.exact = 1.0f;
        this.prefix = 0.3f;
        this.fuzzy = 0.2f;
    }
}
