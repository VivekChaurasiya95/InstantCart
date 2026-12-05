package com.squareup.wire;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0002\b\u0007\u001a\"\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u001a\"\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\f2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"forEachTag", "Lokio/ByteString;", "Lcom/squareup/wire/ProtoReader32;", "tagHandler", "Lkotlin/Function1;", "", "", "-forEachTag", "ProtoReader32", "source", "pos", "limit", "", "wire-runtime"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProtoReader32Kt {
    @NotNull
    /* JADX INFO: renamed from: -forEachTag, reason: not valid java name */
    public static final ByteString m255forEachTag(@NotNull ProtoReader32 protoReader32, @NotNull Function1<? super Integer, ? extends Object> function1) throws IOException {
        protoReader32.getClass();
        function1.getClass();
        int iBeginMessage = protoReader32.beginMessage();
        while (true) {
            int iNextTag = protoReader32.nextTag();
            if (iNextTag == -1) {
                return protoReader32.endMessageAndGetUnknownFields(iBeginMessage);
            }
            function1.invoke(Integer.valueOf(iNextTag));
        }
    }

    @NotNull
    public static final ProtoReader32 ProtoReader32(@NotNull ByteString byteString, int i2, int i3) {
        byteString.getClass();
        return new ByteArrayProtoReader32(byteString.t(), i2, i3);
    }

    public static ProtoReader32 ProtoReader32$default(ByteString byteString, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = byteString.e();
        }
        return ProtoReader32(byteString, i2, i3);
    }

    @NotNull
    public static final ProtoReader32 ProtoReader32(@NotNull byte[] bArr, int i2, int i3) {
        bArr.getClass();
        return new ByteArrayProtoReader32(bArr, i2, i3);
    }

    public static /* synthetic */ ProtoReader32 ProtoReader32$default(byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        return ProtoReader32(bArr, i2, i3);
    }
}
