package com.squareup.wire;

import androidx.camera.camera2.internal.l;
import com.moengage.richnotification.internal.builder.i;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.ByteString;
import okio.e;
import okio.f;
import okio.g;
import okio.l0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0012\u0018\u0000 @2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0013\u001a\u00020\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010\bJ\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\bJ\u0015\u0010$\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\bJ\u0015\u0010'\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020#¢\u0006\u0004\b'\u0010%R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00108\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010<\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b:\u0010;R\u0011\u0010?\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/squareup/wire/ReverseProtoWriter;", "", "<init>", "()V", "", "minByteCount", "", "require", "(I)V", "emitCurrentSegment", "Lokio/g;", "sink", "writeTo", "(Lokio/g;)V", "Lkotlin/Function1;", "Lcom/squareup/wire/ProtoWriter;", t.TYPE_BLOCK, "writeForward$wire_runtime", "(Lkotlin/jvm/functions/Function1;)V", "writeForward", "Lokio/ByteString;", "value", "writeBytes", "(Lokio/ByteString;)V", "", "writeString", "(Ljava/lang/String;)V", "fieldNumber", "Lcom/squareup/wire/FieldEncoding;", "fieldEncoding", "writeTag", "(ILcom/squareup/wire/FieldEncoding;)V", "writeSignedVarint32$wire_runtime", "writeSignedVarint32", "writeVarint32", "", "writeVarint64", "(J)V", "writeFixed32", "writeFixed64", "Lokio/f;", "tail", "Lokio/f;", "head", "Lokio/e;", "cursor", "Lokio/e;", "", "array", "[B", "arrayLimit", "I", "forwardBuffer$delegate", "Lkotlin/Lazy;", "getForwardBuffer", "()Lokio/f;", "forwardBuffer", "forwardWriter$delegate", "getForwardWriter", "()Lcom/squareup/wire/ProtoWriter;", "forwardWriter", "getByteCount", "()I", "byteCount", "Companion", "wire-runtime"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReverseProtoWriter {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final byte[] EMPTY_ARRAY = new byte[0];
    private int arrayLimit;

    /* JADX INFO: renamed from: forwardBuffer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy forwardBuffer;

    /* JADX INFO: renamed from: forwardWriter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy forwardWriter;

    @NotNull
    private f tail = new f();

    @NotNull
    private f head = new f();

    @NotNull
    private final e cursor = new e();

    @NotNull
    private byte[] array = EMPTY_ARRAY;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/squareup/wire/ReverseProtoWriter$Companion;", "", "<init>", "()V", "EMPTY_ARRAY", "", "wire-runtime"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ReverseProtoWriter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.forwardBuffer = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new i(25));
        this.forwardWriter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.moengage.richnotification.internal.builder.e(this, 5));
    }

    private final void emitCurrentSegment() throws EOFException {
        byte[] bArr = this.array;
        byte[] bArr2 = EMPTY_ARRAY;
        if (bArr == bArr2) {
            return;
        }
        this.cursor.close();
        this.head.skip(this.arrayLimit);
        this.head.T(this.tail);
        f fVar = this.tail;
        this.tail = this.head;
        this.head = fVar;
        this.array = bArr2;
        this.arrayLimit = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f forwardBuffer_delegate$lambda$0() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtoWriter forwardWriter_delegate$lambda$1(ReverseProtoWriter reverseProtoWriter) {
        return new ProtoWriter(reverseProtoWriter.getForwardBuffer());
    }

    private final f getForwardBuffer() {
        return (f) this.forwardBuffer.getF87262a();
    }

    private final ProtoWriter getForwardWriter() {
        return (ProtoWriter) this.forwardWriter.getF87262a();
    }

    private final void require(int minByteCount) throws EOFException {
        if (this.arrayLimit >= minByteCount) {
            return;
        }
        emitCurrentSegment();
        this.head.v(this.cursor);
        e eVar = this.cursor;
        eVar.getClass();
        if (minByteCount <= 0) {
            kotlinx.io.a.q(l.i(minByteCount, "minByteCount <= 0: "));
            return;
        }
        if (minByteCount > 8192) {
            kotlinx.io.a.q(l.i(minByteCount, "minByteCount > Segment.SIZE: "));
            return;
        }
        f fVar = eVar.f88820a;
        if (fVar == null) {
            defpackage.e.f("not attached to a buffer");
            return;
        }
        if (!eVar.b) {
            defpackage.e.f("expandBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = fVar.b;
        l0 l0VarS = fVar.S(minByteCount);
        int i2 = 8192 - l0VarS.f88891c;
        l0VarS.f88891c = 8192;
        fVar.b = ((long) i2) + j2;
        eVar.f88821c = l0VarS;
        eVar.f88822d = j2;
        eVar.f88823e = l0VarS.f88890a;
        eVar.f88824f = 8192 - i2;
        eVar.f88825g = 8192;
        e eVar2 = this.cursor;
        if (eVar2.f88822d == 0) {
            int i3 = eVar2.f88825g;
            byte[] bArr = eVar2.f88823e;
            bArr.getClass();
            if (i3 == bArr.length) {
                byte[] bArr2 = this.cursor.f88823e;
                bArr2.getClass();
                this.array = bArr2;
                this.arrayLimit = this.cursor.f88825g;
                return;
            }
        }
        defpackage.e.f("Check failed.");
    }

    public final int getByteCount() {
        return (this.array.length - this.arrayLimit) + ((int) this.tail.b);
    }

    public final void writeBytes(@NotNull ByteString value) throws EOFException {
        value.getClass();
        int iE = value.e();
        while (iE != 0) {
            require(1);
            int iMin = Math.min(this.arrayLimit, iE);
            int i2 = this.arrayLimit - iMin;
            this.arrayLimit = i2;
            iE -= iMin;
            value.c(iE, this.array, i2, iMin);
        }
    }

    public final void writeFixed32(int value) throws EOFException {
        require(4);
        int i2 = this.arrayLimit;
        int i3 = i2 - 4;
        this.arrayLimit = i3;
        byte[] bArr = this.array;
        bArr[i3] = (byte) (value & 255);
        bArr[i2 - 3] = (byte) ((value >>> 8) & 255);
        bArr[i2 - 2] = (byte) ((value >>> 16) & 255);
        bArr[i2 - 1] = (byte) ((value >>> 24) & 255);
    }

    public final void writeFixed64(long value) throws EOFException {
        require(8);
        int i2 = this.arrayLimit;
        int i3 = i2 - 8;
        this.arrayLimit = i3;
        byte[] bArr = this.array;
        bArr[i3] = (byte) (value & 255);
        bArr[i2 - 7] = (byte) ((value >>> 8) & 255);
        bArr[i2 - 6] = (byte) ((value >>> 16) & 255);
        bArr[i2 - 5] = (byte) ((value >>> 24) & 255);
        bArr[i2 - 4] = (byte) ((value >>> 32) & 255);
        bArr[i2 - 3] = (byte) ((value >>> 40) & 255);
        bArr[i2 - 2] = (byte) ((value >>> 48) & 255);
        bArr[i2 - 1] = (byte) ((value >>> 56) & 255);
    }

    public final void writeForward$wire_runtime(@NotNull Function1<? super ProtoWriter, Unit> block) throws IOException {
        block.getClass();
        block.invoke(getForwardWriter());
        f forwardBuffer = getForwardBuffer();
        writeBytes(forwardBuffer.m0(forwardBuffer.b));
    }

    public final void writeSignedVarint32$wire_runtime(int value) throws EOFException {
        if (value >= 0) {
            writeVarint32(value);
        } else {
            writeVarint64(value);
        }
    }

    public final void writeString(@NotNull String value) throws EOFException {
        value.getClass();
        int length = value.length() - 1;
        while (length >= 0) {
            int i2 = length - 1;
            char cCharAt = value.charAt(length);
            if (cCharAt < 128) {
                require(1);
                int i3 = this.arrayLimit;
                byte[] bArr = this.array;
                int i4 = i3 - 1;
                bArr[i4] = (byte) cCharAt;
                int iMax = Math.max(-1, i2 - i4);
                int i5 = i4;
                length = i2;
                while (length > iMax) {
                    char cCharAt2 = value.charAt(length);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    length--;
                    i5--;
                    bArr[i5] = (byte) cCharAt2;
                }
                this.arrayLimit = i5;
            } else {
                if (cCharAt < 2048) {
                    require(2);
                    byte[] bArr2 = this.array;
                    int i6 = this.arrayLimit;
                    int i7 = i6 - 1;
                    this.arrayLimit = i7;
                    bArr2[i7] = (byte) (128 | (cCharAt & '?'));
                    int i8 = i6 - 2;
                    this.arrayLimit = i8;
                    bArr2[i8] = (byte) ((cCharAt >> 6) | 192);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    require(3);
                    byte[] bArr3 = this.array;
                    int i9 = this.arrayLimit;
                    int i10 = i9 - 1;
                    this.arrayLimit = i10;
                    bArr3[i10] = (byte) ((cCharAt & '?') | 128);
                    int i11 = i9 - 2;
                    this.arrayLimit = i11;
                    bArr3[i11] = (byte) (128 | (63 & (cCharAt >> 6)));
                    int i12 = i9 - 3;
                    this.arrayLimit = i12;
                    bArr3[i12] = (byte) ((cCharAt >> '\f') | 224);
                } else {
                    char cCharAt3 = i2 >= 0 ? value.charAt(i2) : (char) 65535;
                    if (cCharAt3 > 56319 || 56320 > cCharAt || cCharAt >= 57344) {
                        require(1);
                        byte[] bArr4 = this.array;
                        int i13 = this.arrayLimit - 1;
                        this.arrayLimit = i13;
                        bArr4[i13] = 63;
                    } else {
                        length -= 2;
                        int i14 = (((cCharAt3 & 1023) << 10) | (cCharAt & 1023)) + Streams.DEFAULT_BUFFER_SIZE;
                        require(4);
                        byte[] bArr5 = this.array;
                        int i15 = this.arrayLimit;
                        int i16 = i15 - 1;
                        this.arrayLimit = i16;
                        bArr5[i16] = (byte) ((i14 & 63) | 128);
                        int i17 = i15 - 2;
                        this.arrayLimit = i17;
                        bArr5[i17] = (byte) (((i14 >> 6) & 63) | 128);
                        int i18 = i15 - 3;
                        this.arrayLimit = i18;
                        bArr5[i18] = (byte) (128 | (63 & (i14 >> 12)));
                        int i19 = i15 - 4;
                        this.arrayLimit = i19;
                        bArr5[i19] = (byte) ((i14 >> 18) | 240);
                    }
                }
                length = i2;
            }
        }
    }

    public final void writeTag(int fieldNumber, @NotNull FieldEncoding fieldEncoding) {
        fieldEncoding.getClass();
        writeVarint32(ProtoWriter.INSTANCE.makeTag$wire_runtime(fieldNumber, fieldEncoding));
    }

    public final void writeTo(@NotNull g sink) throws IOException {
        sink.getClass();
        emitCurrentSegment();
        sink.T(this.tail);
    }

    public final void writeVarint32(int value) {
        int iVarint32Size$wire_runtime = ProtoWriter.INSTANCE.varint32Size$wire_runtime(value);
        require(iVarint32Size$wire_runtime);
        int i2 = this.arrayLimit - iVarint32Size$wire_runtime;
        this.arrayLimit = i2;
        while (true) {
            int i3 = value & (-128);
            byte[] bArr = this.array;
            if (i3 == 0) {
                bArr[i2] = (byte) value;
                return;
            } else {
                bArr[i2] = (byte) ((value & 127) | 128);
                value >>>= 7;
                i2++;
            }
        }
    }

    public final void writeVarint64(long value) throws EOFException {
        int iVarint64Size$wire_runtime = ProtoWriter.INSTANCE.varint64Size$wire_runtime(value);
        require(iVarint64Size$wire_runtime);
        int i2 = this.arrayLimit - iVarint64Size$wire_runtime;
        this.arrayLimit = i2;
        while (true) {
            long j2 = (-128) & value;
            byte[] bArr = this.array;
            if (j2 == 0) {
                bArr[i2] = (byte) value;
                return;
            } else {
                bArr[i2] = (byte) ((127 & value) | 128);
                value >>>= 7;
                i2++;
            }
        }
    }
}
