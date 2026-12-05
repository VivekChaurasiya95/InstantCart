package in.swiggy.android.tejas.im.feature.model;

import com.airbnb.lottie.compose.a;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.imPdp.deeplink.NativePDPProcessor;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/IMMigrationDataModel;", "Ljava/io/Serializable;", "categoryListing", "", "campaignCollection", "mxn", "collection", NativePDPProcessor.PERF_SCREEN_NAME_PDP, "recipe", "<init>", "(ZZZZZZ)V", "getCategoryListing", "()Z", "getCampaignCollection", "getMxn", "getCollection", "getPdp", "getRecipe", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class IMMigrationDataModel implements Serializable {

    @SerializedName("campaignCollection")
    private final boolean campaignCollection;

    @SerializedName("categoryListing")
    private final boolean categoryListing;

    @SerializedName("collection")
    private final boolean collection;

    @SerializedName("mxn")
    private final boolean mxn;

    @SerializedName(NativePDPProcessor.PERF_SCREEN_NAME_PDP)
    private final boolean pdp;

    @SerializedName("recipe")
    private final boolean recipe;

    public IMMigrationDataModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.categoryListing = z;
        this.campaignCollection = z2;
        this.mxn = z3;
        this.collection = z4;
        this.pdp = z5;
        this.recipe = z6;
    }

    public static /* synthetic */ IMMigrationDataModel copy$default(IMMigrationDataModel iMMigrationDataModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = iMMigrationDataModel.categoryListing;
        }
        if ((i2 & 2) != 0) {
            z2 = iMMigrationDataModel.campaignCollection;
        }
        if ((i2 & 4) != 0) {
            z3 = iMMigrationDataModel.mxn;
        }
        if ((i2 & 8) != 0) {
            z4 = iMMigrationDataModel.collection;
        }
        if ((i2 & 16) != 0) {
            z5 = iMMigrationDataModel.pdp;
        }
        if ((i2 & 32) != 0) {
            z6 = iMMigrationDataModel.recipe;
        }
        boolean z7 = z5;
        boolean z8 = z6;
        return iMMigrationDataModel.copy(z, z2, z3, z4, z7, z8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCategoryListing() {
        return this.categoryListing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCampaignCollection() {
        return this.campaignCollection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getMxn() {
        return this.mxn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCollection() {
        return this.collection;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPdp() {
        return this.pdp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRecipe() {
        return this.recipe;
    }

    @NotNull
    public final IMMigrationDataModel copy(boolean categoryListing, boolean campaignCollection, boolean mxn, boolean collection, boolean pdp, boolean recipe) {
        return new IMMigrationDataModel(categoryListing, campaignCollection, mxn, collection, pdp, recipe);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IMMigrationDataModel)) {
            return false;
        }
        IMMigrationDataModel iMMigrationDataModel = (IMMigrationDataModel) other;
        return this.categoryListing == iMMigrationDataModel.categoryListing && this.campaignCollection == iMMigrationDataModel.campaignCollection && this.mxn == iMMigrationDataModel.mxn && this.collection == iMMigrationDataModel.collection && this.pdp == iMMigrationDataModel.pdp && this.recipe == iMMigrationDataModel.recipe;
    }

    public final boolean getCampaignCollection() {
        return this.campaignCollection;
    }

    public final boolean getCategoryListing() {
        return this.categoryListing;
    }

    public final boolean getCollection() {
        return this.collection;
    }

    public final boolean getMxn() {
        return this.mxn;
    }

    public final boolean getPdp() {
        return this.pdp;
    }

    public final boolean getRecipe() {
        return this.recipe;
    }

    public int hashCode() {
        return Boolean.hashCode(this.recipe) + w.c(w.c(w.c(w.c(Boolean.hashCode(this.categoryListing) * 31, 31, this.campaignCollection), 31, this.mxn), 31, this.collection), 31, this.pdp);
    }

    @NotNull
    public String toString() {
        boolean z = this.categoryListing;
        boolean z2 = this.campaignCollection;
        boolean z3 = this.mxn;
        boolean z4 = this.collection;
        boolean z5 = this.pdp;
        boolean z6 = this.recipe;
        StringBuilder sbQ = x0.q("IMMigrationDataModel(categoryListing=", ", campaignCollection=", ", mxn=", z, z2);
        a.A(sbQ, z3, ", collection=", z4, ", pdp=");
        return k.k(sbQ, z5, ", recipe=", z6, ")");
    }
}
