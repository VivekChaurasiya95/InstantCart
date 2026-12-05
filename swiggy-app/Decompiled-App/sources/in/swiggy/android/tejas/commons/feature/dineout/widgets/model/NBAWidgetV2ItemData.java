package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ItemData;", "", "header", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderData;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subTitle", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "media", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "action", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderData;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderData;", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubTitle", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getMedia", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "getAction", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ActionData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NBAWidgetV2ItemData {
    private final NBAWidgetV2ActionData action;
    private final CTA cta;
    private final NBAHeaderData header;
    private final NBALiteMediaData media;
    private final TextInfoV2 subTitle;
    private final TextInfoV2 title;

    public NBAWidgetV2ItemData(NBAHeaderData nBAHeaderData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, NBALiteMediaData nBALiteMediaData, NBAWidgetV2ActionData nBAWidgetV2ActionData) {
        this.header = nBAHeaderData;
        this.title = textInfoV2;
        this.subTitle = textInfoV3;
        this.cta = cta;
        this.media = nBALiteMediaData;
        this.action = nBAWidgetV2ActionData;
    }

    public static /* synthetic */ NBAWidgetV2ItemData copy$default(NBAWidgetV2ItemData nBAWidgetV2ItemData, NBAHeaderData nBAHeaderData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, NBALiteMediaData nBALiteMediaData, NBAWidgetV2ActionData nBAWidgetV2ActionData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nBAHeaderData = nBAWidgetV2ItemData.header;
        }
        if ((i2 & 2) != 0) {
            textInfoV2 = nBAWidgetV2ItemData.title;
        }
        if ((i2 & 4) != 0) {
            textInfoV3 = nBAWidgetV2ItemData.subTitle;
        }
        if ((i2 & 8) != 0) {
            cta = nBAWidgetV2ItemData.cta;
        }
        if ((i2 & 16) != 0) {
            nBALiteMediaData = nBAWidgetV2ItemData.media;
        }
        if ((i2 & 32) != 0) {
            nBAWidgetV2ActionData = nBAWidgetV2ItemData.action;
        }
        NBALiteMediaData nBALiteMediaData2 = nBALiteMediaData;
        NBAWidgetV2ActionData nBAWidgetV2ActionData2 = nBAWidgetV2ActionData;
        return nBAWidgetV2ItemData.copy(nBAHeaderData, textInfoV2, textInfoV3, cta, nBALiteMediaData2, nBAWidgetV2ActionData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NBAHeaderData getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NBALiteMediaData getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final NBAWidgetV2ActionData getAction() {
        return this.action;
    }

    @NotNull
    public final NBAWidgetV2ItemData copy(NBAHeaderData header, TextInfoV2 title, TextInfoV2 subTitle, CTA cta, NBALiteMediaData media, NBAWidgetV2ActionData action) {
        return new NBAWidgetV2ItemData(header, title, subTitle, cta, media, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NBAWidgetV2ItemData)) {
            return false;
        }
        NBAWidgetV2ItemData nBAWidgetV2ItemData = (NBAWidgetV2ItemData) other;
        return Intrinsics.e(this.header, nBAWidgetV2ItemData.header) && Intrinsics.e(this.title, nBAWidgetV2ItemData.title) && Intrinsics.e(this.subTitle, nBAWidgetV2ItemData.subTitle) && Intrinsics.e(this.cta, nBAWidgetV2ItemData.cta) && Intrinsics.e(this.media, nBAWidgetV2ItemData.media) && Intrinsics.e(this.action, nBAWidgetV2ItemData.action);
    }

    public final NBAWidgetV2ActionData getAction() {
        return this.action;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final NBAHeaderData getHeader() {
        return this.header;
    }

    public final NBALiteMediaData getMedia() {
        return this.media;
    }

    public final TextInfoV2 getSubTitle() {
        return this.subTitle;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public int hashCode() {
        NBAHeaderData nBAHeaderData = this.header;
        int iHashCode = (nBAHeaderData == null ? 0 : nBAHeaderData.hashCode()) * 31;
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        NBALiteMediaData nBALiteMediaData = this.media;
        int iHashCode5 = (iHashCode4 + (nBALiteMediaData == null ? 0 : nBALiteMediaData.hashCode())) * 31;
        NBAWidgetV2ActionData nBAWidgetV2ActionData = this.action;
        return iHashCode5 + (nBAWidgetV2ActionData != null ? nBAWidgetV2ActionData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NBAWidgetV2ItemData(header=" + this.header + ", title=" + this.title + ", subTitle=" + this.subTitle + ", cta=" + this.cta + ", media=" + this.media + ", action=" + this.action + ")";
    }
}
