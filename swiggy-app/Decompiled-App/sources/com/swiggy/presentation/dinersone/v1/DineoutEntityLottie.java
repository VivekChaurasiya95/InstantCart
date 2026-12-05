package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0018B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;", "Lcom/squareup/wire/Message;", "", "", "frequency_capping", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$Lottie;", "lotte_files", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "I", "getFrequency_capping", "()I", "Ljava/lang/String;", "getImage", "()Ljava/lang/String;", "Ljava/util/List;", "getLotte_files", "()Ljava/util/List;", "Lottie", "LottieType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutEntityLottie extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutEntityLottie> ADAPTER = new h0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutEntityLottie.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DineoutEntityLottie", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutEntityLottie$Lottie#ADAPTER", jsonName = "lotteFiles", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Lottie> lotte_files;

    public DineoutEntityLottie(int i2, String str, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutEntityLottie a(DineoutEntityLottie dineoutEntityLottie, List list, ByteString byteString) {
        int i2 = dineoutEntityLottie.frequency_capping;
        String str = dineoutEntityLottie.image;
        dineoutEntityLottie.getClass();
        return new DineoutEntityLottie(i2, str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutEntityLottie)) {
            return false;
        }
        DineoutEntityLottie dineoutEntityLottie = (DineoutEntityLottie) obj;
        return Intrinsics.e(unknownFields(), dineoutEntityLottie.unknownFields()) && this.frequency_capping == dineoutEntityLottie.frequency_capping && Intrinsics.e(this.image, dineoutEntityLottie.image) && Intrinsics.e(this.lotte_files, dineoutEntityLottie.lotte_files);
    }

    public final int getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final List<Lottie> getLotte_files() {
        return this.lotte_files;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.lotte_files.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.frequency_capping, unknownFields().hashCode() * 37, 37), 37, this.image);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.frequency_capping, "frequency_capping=", arrayList);
        com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
        if (!this.lotte_files.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("lotte_files=", arrayList, this.lotte_files);
        }
        return CollectionsKt.b0(arrayList, ", ", "DineoutEntityLottie{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LOTTIE_TYPE_INVALID", "LOTTIE_TYPE_SHARE", "LOTTIE_TYPE_FAVOURITE", "LOTTIE_TYPE_NON_FAVOURITE", "Unrecognized", "Companion", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_FAVOURITE;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_NON_FAVOURITE;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_SHARE;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LottieType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LottieType> ADAPTER = new j0(kotlin.jvm.internal.q.a(LottieType.class), Syntax.PROTO_3, LOTTIE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27051a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static LottieType a(int i2) {
                if (i2 == 0) {
                    return LOTTIE_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return LOTTIE_TYPE_SHARE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : LOTTIE_TYPE_NON_FAVOURITE.INSTANCE;
                }
                return LOTTIE_TYPE_FAVOURITE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_FAVOURITE;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTIE_TYPE_FAVOURITE extends LottieType {

            @NotNull
            public static final LOTTIE_TYPE_FAVOURITE INSTANCE = new LOTTIE_TYPE_FAVOURITE();

            private LOTTIE_TYPE_FAVOURITE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTIE_TYPE_FAVOURITE);
            }

            public final int hashCode() {
                return -243511120;
            }

            public final String toString() {
                return "LOTTIE_TYPE_FAVOURITE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTIE_TYPE_INVALID extends LottieType {

            @NotNull
            public static final LOTTIE_TYPE_INVALID INSTANCE = new LOTTIE_TYPE_INVALID();

            private LOTTIE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTIE_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1931347010;
            }

            public final String toString() {
                return "LOTTIE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_NON_FAVOURITE;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTIE_TYPE_NON_FAVOURITE extends LottieType {

            @NotNull
            public static final LOTTIE_TYPE_NON_FAVOURITE INSTANCE = new LOTTIE_TYPE_NON_FAVOURITE();

            private LOTTIE_TYPE_NON_FAVOURITE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTIE_TYPE_NON_FAVOURITE);
            }

            public final int hashCode() {
                return -738239970;
            }

            public final String toString() {
                return "LOTTIE_TYPE_NON_FAVOURITE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$LOTTIE_TYPE_SHARE;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTIE_TYPE_SHARE extends LottieType {

            @NotNull
            public static final LOTTIE_TYPE_SHARE INSTANCE = new LOTTIE_TYPE_SHARE();

            private LOTTIE_TYPE_SHARE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTIE_TYPE_SHARE);
            }

            public final int hashCode() {
                return -109173914;
            }

            public final String toString() {
                return "LOTTIE_TYPE_SHARE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LottieType {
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

            @Override // com.swiggy.presentation.dinersone.v1.DineoutEntityLottie.LottieType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26786a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LottieType(int i2) {
            this.f27051a = i2;
        }

        @NotNull
        public static final LottieType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26786a() {
            return this.f27051a;
        }

        public /* synthetic */ LottieType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$Lottie;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "type", "", "lotte", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "getType", "()Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "Ljava/lang/String;", "getLotte", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Lottie extends Message {

        @NotNull
        public static final ProtoAdapter<Lottie> ADAPTER = new i0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Lottie.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DineoutEntityLottie.Lottie", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String lotte;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutEntityLottie$LottieType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final LottieType type;

        public /* synthetic */ Lottie(LottieType lottieType, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? LottieType.LOTTIE_TYPE_INVALID.INSTANCE : lottieType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Lottie a(Lottie lottie, ByteString byteString) {
            LottieType lottieType = lottie.type;
            String str = lottie.lotte;
            lottie.getClass();
            return new Lottie(lottieType, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Lottie)) {
                return false;
            }
            Lottie lottie = (Lottie) obj;
            return Intrinsics.e(unknownFields(), lottie.unknownFields()) && Intrinsics.e(this.type, lottie.type) && Intrinsics.e(this.lotte, lottie.lotte);
        }

        @NotNull
        public final String getLotte() {
            return this.lotte;
        }

        @NotNull
        public final LottieType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.lotte.hashCode() + ((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("type=" + this.type);
            com.google.android.gms.internal.ads.a.v("lotte=", Internal.sanitize(this.lotte), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Lottie{", "}", null, 56);
        }

        public Lottie() {
            this(null, null, null, 7, null);
        }

        public Lottie(@NotNull LottieType lottieType, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = lottieType;
            this.lotte = str;
        }
    }

    public DineoutEntityLottie() {
        this(0, null, null, null, 15, null);
    }

    public DineoutEntityLottie(int i2, @NotNull String str, @NotNull List<Lottie> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.frequency_capping = i2;
        this.image = str;
        this.lotte_files = Internal.immutableCopyOf("lotte_files", list);
    }
}
