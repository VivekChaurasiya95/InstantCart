package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DineoutOffer;", "", EntityTileTextContainer.TITLE, "", "titleTextColor", "adjoiningSubtext", "adjoiningSubtextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleTextColor", "getAdjoiningSubtext", "getAdjoiningSubtextColor", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutOffer {

    @NotNull
    private final String adjoiningSubtext;

    @NotNull
    private final String adjoiningSubtextColor;

    @NotNull
    private final String title;

    @NotNull
    private final String titleTextColor;

    public DineoutOffer(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.title = str;
        this.titleTextColor = str2;
        this.adjoiningSubtext = str3;
        this.adjoiningSubtextColor = str4;
    }

    public static /* synthetic */ DineoutOffer copy$default(DineoutOffer dineoutOffer, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dineoutOffer.title;
        }
        if ((i2 & 2) != 0) {
            str2 = dineoutOffer.titleTextColor;
        }
        if ((i2 & 4) != 0) {
            str3 = dineoutOffer.adjoiningSubtext;
        }
        if ((i2 & 8) != 0) {
            str4 = dineoutOffer.adjoiningSubtextColor;
        }
        return dineoutOffer.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdjoiningSubtext() {
        return this.adjoiningSubtext;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAdjoiningSubtextColor() {
        return this.adjoiningSubtextColor;
    }

    @NotNull
    public final DineoutOffer copy(@NotNull String title, @NotNull String titleTextColor, @NotNull String adjoiningSubtext, @NotNull String adjoiningSubtextColor) {
        title.getClass();
        titleTextColor.getClass();
        adjoiningSubtext.getClass();
        adjoiningSubtextColor.getClass();
        return new DineoutOffer(title, titleTextColor, adjoiningSubtext, adjoiningSubtextColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutOffer)) {
            return false;
        }
        DineoutOffer dineoutOffer = (DineoutOffer) other;
        return Intrinsics.e(this.title, dineoutOffer.title) && Intrinsics.e(this.titleTextColor, dineoutOffer.titleTextColor) && Intrinsics.e(this.adjoiningSubtext, dineoutOffer.adjoiningSubtext) && Intrinsics.e(this.adjoiningSubtextColor, dineoutOffer.adjoiningSubtextColor);
    }

    @NotNull
    public final String getAdjoiningSubtext() {
        return this.adjoiningSubtext;
    }

    @NotNull
    public final String getAdjoiningSubtextColor() {
        return this.adjoiningSubtextColor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleTextColor() {
        return this.titleTextColor;
    }

    public int hashCode() {
        return this.adjoiningSubtextColor.hashCode() + w.b(w.b(this.title.hashCode() * 31, 31, this.titleTextColor), 31, this.adjoiningSubtext);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.titleTextColor;
        return l.w(w.w("DineoutOffer(title=", str, ", titleTextColor=", str2, ", adjoiningSubtext="), this.adjoiningSubtext, ", adjoiningSubtextColor=", this.adjoiningSubtextColor, ")");
    }
}
