package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.activity.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0005%&'()B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData;", "", "header", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Header;", "state", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State;", "cta", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Style;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Header;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Style;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Header;", "getState", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State;", "getCta", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Style;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Header", "State", "Slot", "MoreCTA", "Style", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutBookingSlotsData {
    private final AnalyticsData analyticsData;
    private final MoreCTA cta;
    private final Header header;

    @NotNull
    private final State state;
    private final Style style;

    public /* synthetic */ DineoutBookingSlotsData(Header header, State state, MoreCTA moreCTA, AnalyticsData analyticsData, Style style, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, state, (i2 & 4) != 0 ? null : moreCTA, (i2 & 8) != 0 ? null : analyticsData, (i2 & 16) != 0 ? null : style);
    }

    public static /* synthetic */ DineoutBookingSlotsData copy$default(DineoutBookingSlotsData dineoutBookingSlotsData, Header header, State state, MoreCTA moreCTA, AnalyticsData analyticsData, Style style, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            header = dineoutBookingSlotsData.header;
        }
        if ((i2 & 2) != 0) {
            state = dineoutBookingSlotsData.state;
        }
        if ((i2 & 4) != 0) {
            moreCTA = dineoutBookingSlotsData.cta;
        }
        if ((i2 & 8) != 0) {
            analyticsData = dineoutBookingSlotsData.analyticsData;
        }
        if ((i2 & 16) != 0) {
            style = dineoutBookingSlotsData.style;
        }
        Style style2 = style;
        MoreCTA moreCTA2 = moreCTA;
        return dineoutBookingSlotsData.copy(header, state, moreCTA2, analyticsData, style2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final State getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MoreCTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final DineoutBookingSlotsData copy(Header header, @NotNull State state, MoreCTA cta, AnalyticsData analyticsData, Style style) {
        state.getClass();
        return new DineoutBookingSlotsData(header, state, cta, analyticsData, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutBookingSlotsData)) {
            return false;
        }
        DineoutBookingSlotsData dineoutBookingSlotsData = (DineoutBookingSlotsData) other;
        return Intrinsics.e(this.header, dineoutBookingSlotsData.header) && Intrinsics.e(this.state, dineoutBookingSlotsData.state) && Intrinsics.e(this.cta, dineoutBookingSlotsData.cta) && Intrinsics.e(this.analyticsData, dineoutBookingSlotsData.analyticsData) && Intrinsics.e(this.style, dineoutBookingSlotsData.style);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final MoreCTA getCta() {
        return this.cta;
    }

    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    public final Style getStyle() {
        return this.style;
    }

    public int hashCode() {
        Header header = this.header;
        int iHashCode = (this.state.hashCode() + ((header == null ? 0 : header.hashCode()) * 31)) * 31;
        MoreCTA moreCTA = this.cta;
        int iHashCode2 = (iHashCode + (moreCTA == null ? 0 : moreCTA.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode3 = (iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        Style style = this.style;
        return iHashCode3 + (style != null ? style.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DineoutBookingSlotsData(header=" + this.header + ", state=" + this.state + ", cta=" + this.cta + ", analyticsData=" + this.analyticsData + ", style=" + this.style + ")";
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Header;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "showSeparator", "", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;ZLin/swiggy/android/tejas/commons/listing/grid/model/Padding;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getShowSeparator", "()Z", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Header {
        private final Padding padding;
        private final boolean showSeparator;

        @NotNull
        private final TextInfoV2 text;

        public Header(@NotNull TextInfoV2 textInfoV2, boolean z, Padding padding) {
            textInfoV2.getClass();
            this.text = textInfoV2;
            this.showSeparator = z;
            this.padding = padding;
        }

        public static /* synthetic */ Header copy$default(Header header, TextInfoV2 textInfoV2, boolean z, Padding padding, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                textInfoV2 = header.text;
            }
            if ((i2 & 2) != 0) {
                z = header.showSeparator;
            }
            if ((i2 & 4) != 0) {
                padding = header.padding;
            }
            return header.copy(textInfoV2, z, padding);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextInfoV2 getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShowSeparator() {
            return this.showSeparator;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Padding getPadding() {
            return this.padding;
        }

        @NotNull
        public final Header copy(@NotNull TextInfoV2 text, boolean showSeparator, Padding padding) {
            text.getClass();
            return new Header(text, showSeparator, padding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.e(this.text, header.text) && this.showSeparator == header.showSeparator && Intrinsics.e(this.padding, header.padding);
        }

        public final Padding getPadding() {
            return this.padding;
        }

        public final boolean getShowSeparator() {
            return this.showSeparator;
        }

        @NotNull
        public final TextInfoV2 getText() {
            return this.text;
        }

        public int hashCode() {
            int iC = w.c(this.text.hashCode() * 31, 31, this.showSeparator);
            Padding padding = this.padding;
            return iC + (padding == null ? 0 : padding.hashCode());
        }

        @NotNull
        public String toString() {
            return "Header(text=" + this.text + ", showSeparator=" + this.showSeparator + ", padding=" + this.padding + ")";
        }

        public /* synthetic */ Header(TextInfoV2 textInfoV2, boolean z, Padding padding, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(textInfoV2, z, (i2 & 4) != 0 ? null : padding);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State;", "", "Available", "Empty", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State$Available;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State$Empty;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface State {

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State$Available;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State;", "slots", "", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Slot;", "<init>", "(Ljava/util/List;)V", "getSlots", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Available implements State {

            @NotNull
            private final List<Slot> slots;

            public Available(@NotNull List<Slot> list) {
                list.getClass();
                this.slots = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Available copy$default(Available available, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = available.slots;
                }
                return available.copy(list);
            }

            @NotNull
            public final List<Slot> component1() {
                return this.slots;
            }

            @NotNull
            public final Available copy(@NotNull List<Slot> slots) {
                slots.getClass();
                return new Available(slots);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Available) && Intrinsics.e(this.slots, ((Available) other).slots);
            }

            @NotNull
            public final List<Slot> getSlots() {
                return this.slots;
            }

            public int hashCode() {
                return this.slots.hashCode();
            }

            @NotNull
            public String toString() {
                return a.k("Available(slots=", ")", this.slots);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State$Empty;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$State;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subTitle", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubTitle", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Empty implements State {
            private final TextInfoV2 subTitle;
            private final TextInfoV2 title;

            public /* synthetic */ Empty(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : textInfoV2, (i2 & 2) != 0 ? null : textInfoV3);
            }

            public static /* synthetic */ Empty copy$default(Empty empty, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    textInfoV2 = empty.title;
                }
                if ((i2 & 2) != 0) {
                    textInfoV3 = empty.subTitle;
                }
                return empty.copy(textInfoV2, textInfoV3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextInfoV2 getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextInfoV2 getSubTitle() {
                return this.subTitle;
            }

            @NotNull
            public final Empty copy(TextInfoV2 title, TextInfoV2 subTitle) {
                return new Empty(title, subTitle);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Empty)) {
                    return false;
                }
                Empty empty = (Empty) other;
                return Intrinsics.e(this.title, empty.title) && Intrinsics.e(this.subTitle, empty.subTitle);
            }

            public final TextInfoV2 getSubTitle() {
                return this.subTitle;
            }

            public final TextInfoV2 getTitle() {
                return this.title;
            }

            public int hashCode() {
                TextInfoV2 textInfoV2 = this.title;
                int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
                TextInfoV2 textInfoV3 = this.subTitle;
                return iHashCode + (textInfoV3 != null ? textInfoV3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Empty(title=" + this.title + ", subTitle=" + this.subTitle + ")";
            }

            public Empty(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3) {
                this.title = textInfoV2;
                this.subTitle = textInfoV3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Empty() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA;", "", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "iconStyle", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA$IconStyle;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA$IconStyle;)V", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getIconStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA$IconStyle;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IconStyle", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MoreCTA {

        @NotNull
        private final CTA action;
        private final IconStyle iconStyle;
        private final Dimension width;

        public /* synthetic */ MoreCTA(CTA cta, Dimension dimension, IconStyle iconStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(cta, (i2 & 2) != 0 ? null : dimension, (i2 & 4) != 0 ? null : iconStyle);
        }

        public static /* synthetic */ MoreCTA copy$default(MoreCTA moreCTA, CTA cta, Dimension dimension, IconStyle iconStyle, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                cta = moreCTA.action;
            }
            if ((i2 & 2) != 0) {
                dimension = moreCTA.width;
            }
            if ((i2 & 4) != 0) {
                iconStyle = moreCTA.iconStyle;
            }
            return moreCTA.copy(cta, dimension, iconStyle);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CTA getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Dimension getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final IconStyle getIconStyle() {
            return this.iconStyle;
        }

        @NotNull
        public final MoreCTA copy(@NotNull CTA action, Dimension width, IconStyle iconStyle) {
            action.getClass();
            return new MoreCTA(action, width, iconStyle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoreCTA)) {
                return false;
            }
            MoreCTA moreCTA = (MoreCTA) other;
            return Intrinsics.e(this.action, moreCTA.action) && Intrinsics.e(this.width, moreCTA.width) && Intrinsics.e(this.iconStyle, moreCTA.iconStyle);
        }

        @NotNull
        public final CTA getAction() {
            return this.action;
        }

        public final IconStyle getIconStyle() {
            return this.iconStyle;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            Dimension dimension = this.width;
            int iHashCode2 = (iHashCode + (dimension == null ? 0 : dimension.hashCode())) * 31;
            IconStyle iconStyle = this.iconStyle;
            return iHashCode2 + (iconStyle != null ? iconStyle.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MoreCTA(action=" + this.action + ", width=" + this.width + ", iconStyle=" + this.iconStyle + ")";
        }

        public MoreCTA(@NotNull CTA cta, Dimension dimension, IconStyle iconStyle) {
            cta.getClass();
            this.action = cta;
            this.width = dimension;
            this.iconStyle = iconStyle;
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$MoreCTA$IconStyle;", "", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "color", "", "showIcon", "", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/lang/String;Z)V", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "getColor", "()Ljava/lang/String;", "getShowIcon", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class IconStyle {

            @NotNull
            private final String color;
            private final Dimension height;
            private final boolean showIcon;
            private final Dimension width;

            public /* synthetic */ IconStyle(Dimension dimension, Dimension dimension2, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? "" : str, z);
            }

            public static /* synthetic */ IconStyle copy$default(IconStyle iconStyle, Dimension dimension, Dimension dimension2, String str, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    dimension = iconStyle.width;
                }
                if ((i2 & 2) != 0) {
                    dimension2 = iconStyle.height;
                }
                if ((i2 & 4) != 0) {
                    str = iconStyle.color;
                }
                if ((i2 & 8) != 0) {
                    z = iconStyle.showIcon;
                }
                return iconStyle.copy(dimension, dimension2, str, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Dimension getWidth() {
                return this.width;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Dimension getHeight() {
                return this.height;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getColor() {
                return this.color;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getShowIcon() {
                return this.showIcon;
            }

            @NotNull
            public final IconStyle copy(Dimension width, Dimension height, @NotNull String color, boolean showIcon) {
                color.getClass();
                return new IconStyle(width, height, color, showIcon);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IconStyle)) {
                    return false;
                }
                IconStyle iconStyle = (IconStyle) other;
                return Intrinsics.e(this.width, iconStyle.width) && Intrinsics.e(this.height, iconStyle.height) && Intrinsics.e(this.color, iconStyle.color) && this.showIcon == iconStyle.showIcon;
            }

            @NotNull
            public final String getColor() {
                return this.color;
            }

            public final Dimension getHeight() {
                return this.height;
            }

            public final boolean getShowIcon() {
                return this.showIcon;
            }

            public final Dimension getWidth() {
                return this.width;
            }

            public int hashCode() {
                Dimension dimension = this.width;
                int iHashCode = (dimension == null ? 0 : dimension.hashCode()) * 31;
                Dimension dimension2 = this.height;
                return Boolean.hashCode(this.showIcon) + w.b((iHashCode + (dimension2 != null ? dimension2.hashCode() : 0)) * 31, 31, this.color);
            }

            @NotNull
            public String toString() {
                Dimension dimension = this.width;
                Dimension dimension2 = this.height;
                String str = this.color;
                boolean z = this.showIcon;
                StringBuilder sb = new StringBuilder("IconStyle(width=");
                sb.append(dimension);
                sb.append(", height=");
                sb.append(dimension2);
                sb.append(", color=");
                return x0.n(sb, str, ", showIcon=", z, ")");
            }

            public IconStyle(Dimension dimension, Dimension dimension2, @NotNull String str, boolean z) {
                str.getClass();
                this.width = dimension;
                this.height = dimension2;
                this.color = str;
                this.showIcon = z;
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Slot;", "", "id", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subTitle", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getId", "()Ljava/lang/String;", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubTitle", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Slot {
        private final CTA cta;

        @NotNull
        private final String id;
        private final TextInfoV2 subTitle;

        @NotNull
        private final TextInfoV2 title;

        public Slot(@NotNull String str, @NotNull TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta) {
            str.getClass();
            textInfoV2.getClass();
            this.id = str;
            this.title = textInfoV2;
            this.subTitle = textInfoV3;
            this.cta = cta;
        }

        public static /* synthetic */ Slot copy$default(Slot slot, String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = slot.id;
            }
            if ((i2 & 2) != 0) {
                textInfoV2 = slot.title;
            }
            if ((i2 & 4) != 0) {
                textInfoV3 = slot.subTitle;
            }
            if ((i2 & 8) != 0) {
                cta = slot.cta;
            }
            return slot.copy(str, textInfoV2, textInfoV3, cta);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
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

        @NotNull
        public final Slot copy(@NotNull String id, @NotNull TextInfoV2 title, TextInfoV2 subTitle, CTA cta) {
            id.getClass();
            title.getClass();
            return new Slot(id, title, subTitle, cta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Slot)) {
                return false;
            }
            Slot slot = (Slot) other;
            return Intrinsics.e(this.id, slot.id) && Intrinsics.e(this.title, slot.title) && Intrinsics.e(this.subTitle, slot.subTitle) && Intrinsics.e(this.cta, slot.cta);
        }

        public final CTA getCta() {
            return this.cta;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final TextInfoV2 getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        public final TextInfoV2 getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = (this.title.hashCode() + (this.id.hashCode() * 31)) * 31;
            TextInfoV2 textInfoV2 = this.subTitle;
            int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
            CTA cta = this.cta;
            return iHashCode2 + (cta != null ? cta.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Slot(id=" + this.id + ", title=" + this.title + ", subTitle=" + this.subTitle + ", cta=" + this.cta + ")";
        }

        public /* synthetic */ Slot(String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, textInfoV2, (i2 & 4) != 0 ? null : textInfoV3, (i2 & 8) != 0 ? null : cta);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JM\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutBookingSlotsData$Style;", "", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "backgroundColor", "", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "itemSpacing", "", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;F)V", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "getBackgroundColor", "()Ljava/lang/String;", "getPadding", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getItemSpacing", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Style {

        @NotNull
        private final String backgroundColor;
        private final CornerRadius cornerRadius;
        private final Dimension height;
        private final float itemSpacing;
        private final Padding padding;
        private final Dimension width;

        public /* synthetic */ Style(Dimension dimension, Dimension dimension2, String str, Padding padding, CornerRadius cornerRadius, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, str, (i2 & 8) != 0 ? null : padding, (i2 & 16) != 0 ? null : cornerRadius, f2);
        }

        public static /* synthetic */ Style copy$default(Style style, Dimension dimension, Dimension dimension2, String str, Padding padding, CornerRadius cornerRadius, float f2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dimension = style.width;
            }
            if ((i2 & 2) != 0) {
                dimension2 = style.height;
            }
            if ((i2 & 4) != 0) {
                str = style.backgroundColor;
            }
            if ((i2 & 8) != 0) {
                padding = style.padding;
            }
            if ((i2 & 16) != 0) {
                cornerRadius = style.cornerRadius;
            }
            if ((i2 & 32) != 0) {
                f2 = style.itemSpacing;
            }
            CornerRadius cornerRadius2 = cornerRadius;
            float f3 = f2;
            return style.copy(dimension, dimension2, str, padding, cornerRadius2, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Dimension getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Dimension getHeight() {
            return this.height;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Padding getPadding() {
            return this.padding;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final CornerRadius getCornerRadius() {
            return this.cornerRadius;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getItemSpacing() {
            return this.itemSpacing;
        }

        @NotNull
        public final Style copy(Dimension width, Dimension height, @NotNull String backgroundColor, Padding padding, CornerRadius cornerRadius, float itemSpacing) {
            backgroundColor.getClass();
            return new Style(width, height, backgroundColor, padding, cornerRadius, itemSpacing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Style)) {
                return false;
            }
            Style style = (Style) other;
            return Intrinsics.e(this.width, style.width) && Intrinsics.e(this.height, style.height) && Intrinsics.e(this.backgroundColor, style.backgroundColor) && Intrinsics.e(this.padding, style.padding) && Intrinsics.e(this.cornerRadius, style.cornerRadius) && Float.compare(this.itemSpacing, style.itemSpacing) == 0;
        }

        @NotNull
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        public final CornerRadius getCornerRadius() {
            return this.cornerRadius;
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final float getItemSpacing() {
            return this.itemSpacing;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public int hashCode() {
            Dimension dimension = this.width;
            int iHashCode = (dimension == null ? 0 : dimension.hashCode()) * 31;
            Dimension dimension2 = this.height;
            int iB = w.b((iHashCode + (dimension2 == null ? 0 : dimension2.hashCode())) * 31, 31, this.backgroundColor);
            Padding padding = this.padding;
            int iHashCode2 = (iB + (padding == null ? 0 : padding.hashCode())) * 31;
            CornerRadius cornerRadius = this.cornerRadius;
            return Float.hashCode(this.itemSpacing) + ((iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 31);
        }

        @NotNull
        public String toString() {
            return "Style(width=" + this.width + ", height=" + this.height + ", backgroundColor=" + this.backgroundColor + ", padding=" + this.padding + ", cornerRadius=" + this.cornerRadius + ", itemSpacing=" + this.itemSpacing + ")";
        }

        public Style(Dimension dimension, Dimension dimension2, @NotNull String str, Padding padding, CornerRadius cornerRadius, float f2) {
            str.getClass();
            this.width = dimension;
            this.height = dimension2;
            this.backgroundColor = str;
            this.padding = padding;
            this.cornerRadius = cornerRadius;
            this.itemSpacing = f2;
        }
    }

    public DineoutBookingSlotsData(Header header, @NotNull State state, MoreCTA moreCTA, AnalyticsData analyticsData, Style style) {
        state.getClass();
        this.header = header;
        this.state = state;
        this.cta = moreCTA;
        this.analyticsData = analyticsData;
        this.style = style;
    }
}
