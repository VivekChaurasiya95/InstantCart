package com.swiggy.platform.shared.marketplace.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u001a\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0019 !\"#$%&'()*+,-./012345678¨\u00069"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BUSINESS_LINE_INVALID", "BUSINESS_LINE_REGULAR", "BUSINESS_LINE_POP", "BUSINESS_LINE_DAILY", "BUSINESS_LINE_STORES", "BUSINESS_LINE_GO", "BUSINESS_LINE_GENIE", "BUSINESS_LINE_INSTAMART", "BUSINESS_LINE_GENIE_FOR_BUSINESS", "BUSINESS_LINE_CAFE", "BUSINESS_LINE_DINEOUT", "BUSINESS_LINE_GENIEB2B", "BUSINESS_LINE_BAZAAR", "BUSINESS_LINE_MINIS", "BUSINESS_LINE_HANDPICKED", "BUSINESS_LINE_INSTAMAX", "BUSINESS_LINE_INSANELYGOOD", "BUSINESS_LINE_YELLO", "BUSINESS_LINE_ASSURE", "BUSINESS_LINE_TEZZ", "BUSINESS_LINE_GIFTING", "BUSINESS_LINE_CREW", "BUSINESS_LINE_JUST", "BUSINESS_LINE_HOTEL", "Unrecognized", "Companion", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_ASSURE;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_BAZAAR;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_CAFE;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_CREW;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_DAILY;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_DINEOUT;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GENIE;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GENIEB2B;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GENIE_FOR_BUSINESS;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GIFTING;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GO;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_HANDPICKED;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_HOTEL;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INSANELYGOOD;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INSTAMART;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INSTAMAX;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INVALID;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_JUST;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_MINIS;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_POP;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_REGULAR;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_STORES;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_TEZZ;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_YELLO;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$Unrecognized;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BusinessLine implements WireEnum {

    @NotNull
    public static final ProtoAdapter<BusinessLine> ADAPTER = new a(q.a(BusinessLine.class), Syntax.PROTO_3, BUSINESS_LINE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27024a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_ASSURE;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_ASSURE extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_ASSURE INSTANCE = new BUSINESS_LINE_ASSURE();

        private BUSINESS_LINE_ASSURE() {
            super(18, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_ASSURE);
        }

        public final int hashCode() {
            return 1390095096;
        }

        public final String toString() {
            return "BUSINESS_LINE_ASSURE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_BAZAAR;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class BUSINESS_LINE_BAZAAR extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_BAZAAR INSTANCE = new BUSINESS_LINE_BAZAAR();

        private BUSINESS_LINE_BAZAAR() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_BAZAAR);
        }

        public final int hashCode() {
            return 1402289672;
        }

        public final String toString() {
            return "BUSINESS_LINE_BAZAAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_CAFE;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_CAFE extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_CAFE INSTANCE = new BUSINESS_LINE_CAFE();

        private BUSINESS_LINE_CAFE() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_CAFE);
        }

        public final int hashCode() {
            return -901303922;
        }

        public final String toString() {
            return "BUSINESS_LINE_CAFE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_CREW;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_CREW extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_CREW INSTANCE = new BUSINESS_LINE_CREW();

        private BUSINESS_LINE_CREW() {
            super(21, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_CREW);
        }

        public final int hashCode() {
            return -901287598;
        }

        public final String toString() {
            return "BUSINESS_LINE_CREW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_DAILY;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_DAILY extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_DAILY INSTANCE = new BUSINESS_LINE_DAILY();

        private BUSINESS_LINE_DAILY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_DAILY);
        }

        public final int hashCode() {
            return 2125276200;
        }

        public final String toString() {
            return "BUSINESS_LINE_DAILY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_DINEOUT;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_DINEOUT extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_DINEOUT INSTANCE = new BUSINESS_LINE_DINEOUT();

        private BUSINESS_LINE_DINEOUT() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_DINEOUT);
        }

        public final int hashCode() {
            return -1780569311;
        }

        public final String toString() {
            return "BUSINESS_LINE_DINEOUT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GENIE;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_GENIE extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_GENIE INSTANCE = new BUSINESS_LINE_GENIE();

        private BUSINESS_LINE_GENIE() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_GENIE);
        }

        public final int hashCode() {
            return 2128170619;
        }

        public final String toString() {
            return "BUSINESS_LINE_GENIE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GENIEB2B;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_GENIEB2B extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_GENIEB2B INSTANCE = new BUSINESS_LINE_GENIEB2B();

        private BUSINESS_LINE_GENIEB2B() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_GENIEB2B);
        }

        public final int hashCode() {
            return -1976247881;
        }

        public final String toString() {
            return "BUSINESS_LINE_GENIEB2B";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GENIE_FOR_BUSINESS;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_GENIE_FOR_BUSINESS extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_GENIE_FOR_BUSINESS INSTANCE = new BUSINESS_LINE_GENIE_FOR_BUSINESS();

        private BUSINESS_LINE_GENIE_FOR_BUSINESS() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_GENIE_FOR_BUSINESS);
        }

        public final int hashCode() {
            return 29440474;
        }

        public final String toString() {
            return "BUSINESS_LINE_GENIE_FOR_BUSINESS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GIFTING;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_GIFTING extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_GIFTING INSTANCE = new BUSINESS_LINE_GIFTING();

        private BUSINESS_LINE_GIFTING() {
            super(20, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_GIFTING);
        }

        public final int hashCode() {
            return 874994433;
        }

        public final String toString() {
            return "BUSINESS_LINE_GIFTING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_GO;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final /* data */ class BUSINESS_LINE_GO extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_GO INSTANCE = new BUSINESS_LINE_GO();

        private BUSINESS_LINE_GO() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_GO);
        }

        public final int hashCode() {
            return -1203171047;
        }

        public final String toString() {
            return "BUSINESS_LINE_GO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_HANDPICKED;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_HANDPICKED extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_HANDPICKED INSTANCE = new BUSINESS_LINE_HANDPICKED();

        private BUSINESS_LINE_HANDPICKED() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_HANDPICKED);
        }

        public final int hashCode() {
            return 2119019744;
        }

        public final String toString() {
            return "BUSINESS_LINE_HANDPICKED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_HOTEL;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_HOTEL extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_HOTEL INSTANCE = new BUSINESS_LINE_HOTEL();

        private BUSINESS_LINE_HOTEL() {
            super(23, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_HOTEL);
        }

        public final int hashCode() {
            return 2129397699;
        }

        public final String toString() {
            return "BUSINESS_LINE_HOTEL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INSANELYGOOD;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_INSANELYGOOD extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_INSANELYGOOD INSTANCE = new BUSINESS_LINE_INSANELYGOOD();

        private BUSINESS_LINE_INSANELYGOOD() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_INSANELYGOOD);
        }

        public final int hashCode() {
            return 776819301;
        }

        public final String toString() {
            return "BUSINESS_LINE_INSANELYGOOD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INSTAMART;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_INSTAMART extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_INSTAMART INSTANCE = new BUSINESS_LINE_INSTAMART();

        private BUSINESS_LINE_INSTAMART() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_INSTAMART);
        }

        public final int hashCode() {
            return -1494539584;
        }

        public final String toString() {
            return "BUSINESS_LINE_INSTAMART";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INSTAMAX;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_INSTAMAX extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_INSTAMAX INSTANCE = new BUSINESS_LINE_INSTAMAX();

        private BUSINESS_LINE_INSTAMAX() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_INSTAMAX);
        }

        public final int hashCode() {
            return 1060167706;
        }

        public final String toString() {
            return "BUSINESS_LINE_INSTAMAX";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_INVALID;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_INVALID extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_INVALID INSTANCE = new BUSINESS_LINE_INVALID();

        private BUSINESS_LINE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_INVALID);
        }

        public final int hashCode() {
            return -1487606714;
        }

        public final String toString() {
            return "BUSINESS_LINE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_JUST;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_JUST extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_JUST INSTANCE = new BUSINESS_LINE_JUST();

        private BUSINESS_LINE_JUST() {
            super(22, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_JUST);
        }

        public final int hashCode() {
            return -901075747;
        }

        public final String toString() {
            return "BUSINESS_LINE_JUST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_MINIS;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_MINIS extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_MINIS INSTANCE = new BUSINESS_LINE_MINIS();

        private BUSINESS_LINE_MINIS() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_MINIS);
        }

        public final int hashCode() {
            return 2133830923;
        }

        public final String toString() {
            return "BUSINESS_LINE_MINIS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_POP;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_POP extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_POP INSTANCE = new BUSINESS_LINE_POP();

        private BUSINESS_LINE_POP() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_POP);
        }

        public final int hashCode() {
            return 1356411936;
        }

        public final String toString() {
            return "BUSINESS_LINE_POP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_REGULAR;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_REGULAR extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_REGULAR INSTANCE = new BUSINESS_LINE_REGULAR();

        private BUSINESS_LINE_REGULAR() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_REGULAR);
        }

        public final int hashCode() {
            return 1934039531;
        }

        public final String toString() {
            return "BUSINESS_LINE_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_STORES;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_STORES extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_STORES INSTANCE = new BUSINESS_LINE_STORES();

        private BUSINESS_LINE_STORES() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_STORES);
        }

        public final int hashCode() {
            return 1906220899;
        }

        public final String toString() {
            return "BUSINESS_LINE_STORES";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_TEZZ;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_TEZZ extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_TEZZ INSTANCE = new BUSINESS_LINE_TEZZ();

        private BUSINESS_LINE_TEZZ() {
            super(19, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_TEZZ);
        }

        public final int hashCode() {
            return -900792990;
        }

        public final String toString() {
            return "BUSINESS_LINE_TEZZ";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$BUSINESS_LINE_YELLO;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_YELLO extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_YELLO INSTANCE = new BUSINESS_LINE_YELLO();

        private BUSINESS_LINE_YELLO() {
            super(17, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_YELLO);
        }

        public final int hashCode() {
            return 2144792178;
        }

        public final String toString() {
            return "BUSINESS_LINE_YELLO";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static BusinessLine a(int i2) {
            switch (i2) {
                case 0:
                    return BUSINESS_LINE_INVALID.INSTANCE;
                case 1:
                    return BUSINESS_LINE_REGULAR.INSTANCE;
                case 2:
                    return BUSINESS_LINE_POP.INSTANCE;
                case 3:
                    return BUSINESS_LINE_DAILY.INSTANCE;
                case 4:
                    return BUSINESS_LINE_STORES.INSTANCE;
                case 5:
                    return BUSINESS_LINE_GO.INSTANCE;
                case 6:
                    return BUSINESS_LINE_GENIE.INSTANCE;
                case 7:
                    return BUSINESS_LINE_INSTAMART.INSTANCE;
                case 8:
                    return BUSINESS_LINE_GENIE_FOR_BUSINESS.INSTANCE;
                case 9:
                    return BUSINESS_LINE_CAFE.INSTANCE;
                case 10:
                    return BUSINESS_LINE_DINEOUT.INSTANCE;
                case 11:
                    return BUSINESS_LINE_GENIEB2B.INSTANCE;
                case 12:
                    return BUSINESS_LINE_BAZAAR.INSTANCE;
                case 13:
                    return BUSINESS_LINE_MINIS.INSTANCE;
                case 14:
                    return BUSINESS_LINE_HANDPICKED.INSTANCE;
                case 15:
                    return BUSINESS_LINE_INSTAMAX.INSTANCE;
                case 16:
                    return BUSINESS_LINE_INSANELYGOOD.INSTANCE;
                case 17:
                    return BUSINESS_LINE_YELLO.INSTANCE;
                case 18:
                    return BUSINESS_LINE_ASSURE.INSTANCE;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return BUSINESS_LINE_TEZZ.INSTANCE;
                case 20:
                    return BUSINESS_LINE_GIFTING.INSTANCE;
                case 21:
                    return BUSINESS_LINE_CREW.INSTANCE;
                case 22:
                    return BUSINESS_LINE_JUST.INSTANCE;
                case 23:
                    return BUSINESS_LINE_HOTEL.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine$Unrecognized;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "", "value", "<init>", "(I)V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends BusinessLine {
        public final int b;

        public Unrecognized(int i2) {
            super(i2, null);
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
        }

        @Override // com.swiggy.platform.shared.marketplace.v1.BusinessLine, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27024a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private BusinessLine(int i2) {
        this.f27024a = i2;
    }

    @NotNull
    public static final BusinessLine fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27024a() {
        return this.f27024a;
    }

    public /* synthetic */ BusinessLine(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
