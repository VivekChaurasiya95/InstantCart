package in.swiggy.android.composer.feature.shoppingList.data;

import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\t\u0010\u0005¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/composer/feature/shoppingList/data/b;", "", "", "a", "Z", "()Z", "scanEnabled", "b", "voiceEnabled", "c", "writingEnabled", "composer"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("scanEnabled")
    private final boolean scanEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("voiceEnabled")
    private final boolean voiceEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("writingEnabled")
    private final boolean writingEnabled;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getScanEnabled() {
        return this.scanEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getVoiceEnabled() {
        return this.voiceEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getWritingEnabled() {
        return this.writingEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.scanEnabled == bVar.scanEnabled && this.voiceEnabled == bVar.voiceEnabled && this.writingEnabled == bVar.writingEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.writingEnabled) + w.c(Boolean.hashCode(this.scanEnabled) * 31, 31, this.voiceEnabled);
    }

    public final String toString() {
        boolean z = this.scanEnabled;
        boolean z2 = this.voiceEnabled;
        return w.q(x0.q("ShoppingListConfig(scanEnabled=", ", voiceEnabled=", ", writingEnabled=", z, z2), this.writingEnabled, ")");
    }
}
