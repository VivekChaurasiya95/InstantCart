package in.swiggy.android.repositories.saveablecontexts;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/repositories/saveablecontexts/EncodedLocationContextData;", "Ljava/io/Serializable;", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EncodedLocationContextData implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f62815a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f62816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f62817d;

    public EncodedLocationContextData(long j2, String str, double d2, double d3) {
        this.f62815a = j2;
        this.b = str;
        this.f62816c = d2;
        this.f62817d = d3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final double getF62816c() {
        return this.f62816c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getF62817d() {
        return this.f62817d;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getF62815a() {
        return this.f62815a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncodedLocationContextData)) {
            return false;
        }
        EncodedLocationContextData encodedLocationContextData = (EncodedLocationContextData) obj;
        return this.f62815a == encodedLocationContextData.f62815a && this.b.equals(encodedLocationContextData.b) && Double.compare(this.f62816c, encodedLocationContextData.f62816c) == 0 && Double.compare(this.f62817d, encodedLocationContextData.f62817d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f62817d) + a1.b(this.f62816c, w.b(Long.hashCode(this.f62815a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EncodedLocationContextData(timestamp=");
        sb.append(this.f62815a);
        sb.append(", encodedLocationContext=");
        sb.append(this.b);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", lat=", this.f62816c, ", lng=");
        return com.airbnb.lottie.compose.a.p(sb, this.f62817d, ")");
    }
}
