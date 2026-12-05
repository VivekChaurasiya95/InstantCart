package com.swiggy.platform.shared.iso.v1;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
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
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:'\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001&-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQR¨\u0006S"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "IN_SUBDIVISION_INVALID", "IN_SUBDIVISION_AN", "IN_SUBDIVISION_AP", "IN_SUBDIVISION_AR", "IN_SUBDIVISION_AS", "IN_SUBDIVISION_BR", "IN_SUBDIVISION_CH", "IN_SUBDIVISION_CG", "IN_SUBDIVISION_DL", "IN_SUBDIVISION_DH", "IN_SUBDIVISION_GA", "IN_SUBDIVISION_GJ", "IN_SUBDIVISION_HR", "IN_SUBDIVISION_HP", "IN_SUBDIVISION_JK", "IN_SUBDIVISION_JH", "IN_SUBDIVISION_KA", "IN_SUBDIVISION_KL", "IN_SUBDIVISION_LA", "IN_SUBDIVISION_LD", "IN_SUBDIVISION_MP", "IN_SUBDIVISION_MH", "IN_SUBDIVISION_MN", "IN_SUBDIVISION_ML", "IN_SUBDIVISION_MZ", "IN_SUBDIVISION_NL", "IN_SUBDIVISION_OD", "IN_SUBDIVISION_PY", "IN_SUBDIVISION_PB", "IN_SUBDIVISION_RJ", "IN_SUBDIVISION_SK", "IN_SUBDIVISION_TN", "IN_SUBDIVISION_TS", "IN_SUBDIVISION_TR", "IN_SUBDIVISION_UP", "IN_SUBDIVISION_UK", "IN_SUBDIVISION_WB", "Unrecognized", "Companion", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AN;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AS;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_BR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_CG;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_CH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_DH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_DL;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_GA;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_GJ;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_HP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_HR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_INVALID;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_JH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_JK;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_KA;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_KL;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_LA;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_LD;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_ML;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MN;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MZ;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_NL;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_OD;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_PB;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_PY;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_RJ;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_SK;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_TN;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_TR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_TS;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_UK;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_UP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_WB;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision$Unrecognized;", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class InSubdivision implements WireEnum {

    @NotNull
    public static final ProtoAdapter<InSubdivision> ADAPTER = new a(q.a(InSubdivision.class), Syntax.PROTO_3, IN_SUBDIVISION_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27023a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static InSubdivision a(int i2) {
            switch (i2) {
                case 0:
                    return IN_SUBDIVISION_INVALID.INSTANCE;
                case 1:
                    return IN_SUBDIVISION_AN.INSTANCE;
                case 2:
                    return IN_SUBDIVISION_AP.INSTANCE;
                case 3:
                    return IN_SUBDIVISION_AR.INSTANCE;
                case 4:
                    return IN_SUBDIVISION_AS.INSTANCE;
                case 5:
                    return IN_SUBDIVISION_BR.INSTANCE;
                case 6:
                    return IN_SUBDIVISION_CH.INSTANCE;
                case 7:
                    return IN_SUBDIVISION_CG.INSTANCE;
                case 8:
                    return IN_SUBDIVISION_DL.INSTANCE;
                case 9:
                    return IN_SUBDIVISION_DH.INSTANCE;
                case 10:
                    return IN_SUBDIVISION_GA.INSTANCE;
                case 11:
                    return IN_SUBDIVISION_GJ.INSTANCE;
                case 12:
                    return IN_SUBDIVISION_HR.INSTANCE;
                case 13:
                    return IN_SUBDIVISION_HP.INSTANCE;
                case 14:
                    return IN_SUBDIVISION_JK.INSTANCE;
                case 15:
                    return IN_SUBDIVISION_JH.INSTANCE;
                case 16:
                    return IN_SUBDIVISION_KA.INSTANCE;
                case 17:
                    return IN_SUBDIVISION_KL.INSTANCE;
                case 18:
                    return IN_SUBDIVISION_LA.INSTANCE;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return IN_SUBDIVISION_LD.INSTANCE;
                case 20:
                    return IN_SUBDIVISION_MP.INSTANCE;
                case 21:
                    return IN_SUBDIVISION_MH.INSTANCE;
                case 22:
                    return IN_SUBDIVISION_MN.INSTANCE;
                case 23:
                    return IN_SUBDIVISION_ML.INSTANCE;
                case 24:
                    return IN_SUBDIVISION_MZ.INSTANCE;
                case 25:
                    return IN_SUBDIVISION_NL.INSTANCE;
                case 26:
                    return IN_SUBDIVISION_OD.INSTANCE;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return IN_SUBDIVISION_PY.INSTANCE;
                case 28:
                    return IN_SUBDIVISION_PB.INSTANCE;
                case 29:
                    return IN_SUBDIVISION_RJ.INSTANCE;
                case 30:
                    return IN_SUBDIVISION_SK.INSTANCE;
                case 31:
                    return IN_SUBDIVISION_TN.INSTANCE;
                case 32:
                    return IN_SUBDIVISION_TS.INSTANCE;
                case 33:
                    return IN_SUBDIVISION_TR.INSTANCE;
                case 34:
                    return IN_SUBDIVISION_UP.INSTANCE;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    return IN_SUBDIVISION_UK.INSTANCE;
                case 36:
                    return IN_SUBDIVISION_WB.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AN;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_AN extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_AN INSTANCE = new IN_SUBDIVISION_AN();

        private IN_SUBDIVISION_AN() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_AN);
        }

        public final int hashCode() {
            return 285531076;
        }

        public final String toString() {
            return "IN_SUBDIVISION_AN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_AP extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_AP INSTANCE = new IN_SUBDIVISION_AP();

        private IN_SUBDIVISION_AP() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_AP);
        }

        public final int hashCode() {
            return 285531078;
        }

        public final String toString() {
            return "IN_SUBDIVISION_AP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_AR extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_AR INSTANCE = new IN_SUBDIVISION_AR();

        private IN_SUBDIVISION_AR() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_AR);
        }

        public final int hashCode() {
            return 285531080;
        }

        public final String toString() {
            return "IN_SUBDIVISION_AR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_AS;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_AS extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_AS INSTANCE = new IN_SUBDIVISION_AS();

        private IN_SUBDIVISION_AS() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_AS);
        }

        public final int hashCode() {
            return 285531081;
        }

        public final String toString() {
            return "IN_SUBDIVISION_AS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_BR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_BR extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_BR INSTANCE = new IN_SUBDIVISION_BR();

        private IN_SUBDIVISION_BR() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_BR);
        }

        public final int hashCode() {
            return 285531111;
        }

        public final String toString() {
            return "IN_SUBDIVISION_BR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_CG;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_CG extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_CG INSTANCE = new IN_SUBDIVISION_CG();

        private IN_SUBDIVISION_CG() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_CG);
        }

        public final int hashCode() {
            return 285531131;
        }

        public final String toString() {
            return "IN_SUBDIVISION_CG";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_CH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_CH extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_CH INSTANCE = new IN_SUBDIVISION_CH();

        private IN_SUBDIVISION_CH() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_CH);
        }

        public final int hashCode() {
            return 285531132;
        }

        public final String toString() {
            return "IN_SUBDIVISION_CH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_DH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_DH extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_DH INSTANCE = new IN_SUBDIVISION_DH();

        private IN_SUBDIVISION_DH() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_DH);
        }

        public final int hashCode() {
            return 285531163;
        }

        public final String toString() {
            return "IN_SUBDIVISION_DH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_DL;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_DL extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_DL INSTANCE = new IN_SUBDIVISION_DL();

        private IN_SUBDIVISION_DL() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_DL);
        }

        public final int hashCode() {
            return 285531167;
        }

        public final String toString() {
            return "IN_SUBDIVISION_DL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_GA;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_GA extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_GA INSTANCE = new IN_SUBDIVISION_GA();

        private IN_SUBDIVISION_GA() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_GA);
        }

        public final int hashCode() {
            return 285531249;
        }

        public final String toString() {
            return "IN_SUBDIVISION_GA";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_GJ;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_GJ extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_GJ INSTANCE = new IN_SUBDIVISION_GJ();

        private IN_SUBDIVISION_GJ() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_GJ);
        }

        public final int hashCode() {
            return 285531258;
        }

        public final String toString() {
            return "IN_SUBDIVISION_GJ";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_HP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_HP extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_HP INSTANCE = new IN_SUBDIVISION_HP();

        private IN_SUBDIVISION_HP() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_HP);
        }

        public final int hashCode() {
            return 285531295;
        }

        public final String toString() {
            return "IN_SUBDIVISION_HP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_HR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_HR extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_HR INSTANCE = new IN_SUBDIVISION_HR();

        private IN_SUBDIVISION_HR() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_HR);
        }

        public final int hashCode() {
            return 285531297;
        }

        public final String toString() {
            return "IN_SUBDIVISION_HR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_INVALID;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_INVALID extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_INVALID INSTANCE = new IN_SUBDIVISION_INVALID();

        private IN_SUBDIVISION_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_INVALID);
        }

        public final int hashCode() {
            return -1588703072;
        }

        public final String toString() {
            return "IN_SUBDIVISION_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_JH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_JH extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_JH INSTANCE = new IN_SUBDIVISION_JH();

        private IN_SUBDIVISION_JH() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_JH);
        }

        public final int hashCode() {
            return 285531349;
        }

        public final String toString() {
            return "IN_SUBDIVISION_JH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_JK;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_JK extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_JK INSTANCE = new IN_SUBDIVISION_JK();

        private IN_SUBDIVISION_JK() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_JK);
        }

        public final int hashCode() {
            return 285531352;
        }

        public final String toString() {
            return "IN_SUBDIVISION_JK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_KA;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_KA extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_KA INSTANCE = new IN_SUBDIVISION_KA();

        private IN_SUBDIVISION_KA() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_KA);
        }

        public final int hashCode() {
            return 285531373;
        }

        public final String toString() {
            return "IN_SUBDIVISION_KA";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_KL;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_KL extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_KL INSTANCE = new IN_SUBDIVISION_KL();

        private IN_SUBDIVISION_KL() {
            super(17, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_KL);
        }

        public final int hashCode() {
            return 285531384;
        }

        public final String toString() {
            return "IN_SUBDIVISION_KL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_LA;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_LA extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_LA INSTANCE = new IN_SUBDIVISION_LA();

        private IN_SUBDIVISION_LA() {
            super(18, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_LA);
        }

        public final int hashCode() {
            return 285531404;
        }

        public final String toString() {
            return "IN_SUBDIVISION_LA";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_LD;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_LD extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_LD INSTANCE = new IN_SUBDIVISION_LD();

        private IN_SUBDIVISION_LD() {
            super(19, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_LD);
        }

        public final int hashCode() {
            return 285531407;
        }

        public final String toString() {
            return "IN_SUBDIVISION_LD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MH;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_MH extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_MH INSTANCE = new IN_SUBDIVISION_MH();

        private IN_SUBDIVISION_MH() {
            super(21, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_MH);
        }

        public final int hashCode() {
            return 285531442;
        }

        public final String toString() {
            return "IN_SUBDIVISION_MH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_ML;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_ML extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_ML INSTANCE = new IN_SUBDIVISION_ML();

        private IN_SUBDIVISION_ML() {
            super(23, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_ML);
        }

        public final int hashCode() {
            return 285531446;
        }

        public final String toString() {
            return "IN_SUBDIVISION_ML";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MN;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_MN extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_MN INSTANCE = new IN_SUBDIVISION_MN();

        private IN_SUBDIVISION_MN() {
            super(22, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_MN);
        }

        public final int hashCode() {
            return 285531448;
        }

        public final String toString() {
            return "IN_SUBDIVISION_MN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_MP extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_MP INSTANCE = new IN_SUBDIVISION_MP();

        private IN_SUBDIVISION_MP() {
            super(20, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_MP);
        }

        public final int hashCode() {
            return 285531450;
        }

        public final String toString() {
            return "IN_SUBDIVISION_MP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_MZ;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_MZ extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_MZ INSTANCE = new IN_SUBDIVISION_MZ();

        private IN_SUBDIVISION_MZ() {
            super(24, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_MZ);
        }

        public final int hashCode() {
            return 285531460;
        }

        public final String toString() {
            return "IN_SUBDIVISION_MZ";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_NL;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_NL extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_NL INSTANCE = new IN_SUBDIVISION_NL();

        private IN_SUBDIVISION_NL() {
            super(25, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_NL);
        }

        public final int hashCode() {
            return 285531477;
        }

        public final String toString() {
            return "IN_SUBDIVISION_NL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_OD;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_OD extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_OD INSTANCE = new IN_SUBDIVISION_OD();

        private IN_SUBDIVISION_OD() {
            super(26, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_OD);
        }

        public final int hashCode() {
            return 285531500;
        }

        public final String toString() {
            return "IN_SUBDIVISION_OD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_PB;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_PB extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_PB INSTANCE = new IN_SUBDIVISION_PB();

        private IN_SUBDIVISION_PB() {
            super(28, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_PB);
        }

        public final int hashCode() {
            return 285531529;
        }

        public final String toString() {
            return "IN_SUBDIVISION_PB";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_PY;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_PY extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_PY INSTANCE = new IN_SUBDIVISION_PY();

        private IN_SUBDIVISION_PY() {
            super(27, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_PY);
        }

        public final int hashCode() {
            return 285531552;
        }

        public final String toString() {
            return "IN_SUBDIVISION_PY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_RJ;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_RJ extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_RJ INSTANCE = new IN_SUBDIVISION_RJ();

        private IN_SUBDIVISION_RJ() {
            super(29, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_RJ);
        }

        public final int hashCode() {
            return 285531599;
        }

        public final String toString() {
            return "IN_SUBDIVISION_RJ";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_SK;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_SK extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_SK INSTANCE = new IN_SUBDIVISION_SK();

        private IN_SUBDIVISION_SK() {
            super(30, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_SK);
        }

        public final int hashCode() {
            return 285531631;
        }

        public final String toString() {
            return "IN_SUBDIVISION_SK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_TN;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_TN extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_TN INSTANCE = new IN_SUBDIVISION_TN();

        private IN_SUBDIVISION_TN() {
            super(31, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_TN);
        }

        public final int hashCode() {
            return 285531665;
        }

        public final String toString() {
            return "IN_SUBDIVISION_TN";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_TR;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_TR extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_TR INSTANCE = new IN_SUBDIVISION_TR();

        private IN_SUBDIVISION_TR() {
            super(33, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_TR);
        }

        public final int hashCode() {
            return 285531669;
        }

        public final String toString() {
            return "IN_SUBDIVISION_TR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_TS;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_TS extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_TS INSTANCE = new IN_SUBDIVISION_TS();

        private IN_SUBDIVISION_TS() {
            super(32, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_TS);
        }

        public final int hashCode() {
            return 285531670;
        }

        public final String toString() {
            return "IN_SUBDIVISION_TS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_UK;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_UK extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_UK INSTANCE = new IN_SUBDIVISION_UK();

        private IN_SUBDIVISION_UK() {
            super(35, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_UK);
        }

        public final int hashCode() {
            return 285531693;
        }

        public final String toString() {
            return "IN_SUBDIVISION_UK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_UP;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_UP extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_UP INSTANCE = new IN_SUBDIVISION_UP();

        private IN_SUBDIVISION_UP() {
            super(34, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_UP);
        }

        public final int hashCode() {
            return 285531698;
        }

        public final String toString() {
            return "IN_SUBDIVISION_UP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$IN_SUBDIVISION_WB;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "<init>", "()V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class IN_SUBDIVISION_WB extends InSubdivision {

        @NotNull
        public static final IN_SUBDIVISION_WB INSTANCE = new IN_SUBDIVISION_WB();

        private IN_SUBDIVISION_WB() {
            super(36, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IN_SUBDIVISION_WB);
        }

        public final int hashCode() {
            return 285531746;
        }

        public final String toString() {
            return "IN_SUBDIVISION_WB";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/iso/v1/InSubdivision$Unrecognized;", "Lcom/swiggy/platform/shared/iso/v1/InSubdivision;", "", "value", "<init>", "(I)V", "iso"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends InSubdivision {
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

        @Override // com.swiggy.platform.shared.iso.v1.InSubdivision, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27028a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private InSubdivision(int i2) {
        this.f27023a = i2;
    }

    @NotNull
    public static final InSubdivision fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27028a() {
        return this.f27023a;
    }

    public /* synthetic */ InSubdivision(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
