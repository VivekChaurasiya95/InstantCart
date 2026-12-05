package com.newrelic.mobile.fbs;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import com.newrelic.mobile.fbs.hex.HandledException;
import com.newrelic.mobile.fbs.jserror.JsError;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class HexAgentData extends Table {
    public static void addApplicationInfo(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(5, i2, 0);
    }

    public static void addBoolAttributes(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(3, i2, 0);
    }

    public static void addDoubleAttributes(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(2, i2, 0);
    }

    public static void addHandledExceptions(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(4, i2, 0);
    }

    public static void addJsErrors(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(7, i2, 0);
    }

    public static void addLongAttributes(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(1, i2, 0);
    }

    public static void addRequestInfo(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(6, i2, 0);
    }

    public static void addStringAttributes(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2, 0);
    }

    public static int createBoolAttributesVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int createDoubleAttributesVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int createHandledExceptionsVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int createHexAgentData(FlatBufferBuilder flatBufferBuilder, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        flatBufferBuilder.startObject(8);
        addJsErrors(flatBufferBuilder, i9);
        addRequestInfo(flatBufferBuilder, i8);
        addApplicationInfo(flatBufferBuilder, i7);
        addHandledExceptions(flatBufferBuilder, i6);
        addBoolAttributes(flatBufferBuilder, i5);
        addDoubleAttributes(flatBufferBuilder, i4);
        addLongAttributes(flatBufferBuilder, i3);
        addStringAttributes(flatBufferBuilder, i2);
        return endHexAgentData(flatBufferBuilder);
    }

    public static int createJsErrorsVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int createLongAttributesVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int createStringAttributesVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int endHexAgentData(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endObject();
    }

    public static void finishHexAgentDataBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finish(i2);
    }

    public static void finishSizePrefixedHexAgentDataBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finishSizePrefixed(i2);
    }

    public static HexAgentData getRootAsHexAgentData(ByteBuffer byteBuffer, HexAgentData hexAgentData) {
        return hexAgentData.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startBoolAttributesVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public static void startDoubleAttributesVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public static void startHandledExceptionsVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public static void startHexAgentData(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(8);
    }

    public static void startJsErrorsVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public static void startLongAttributesVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public static void startStringAttributesVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public HexAgentData __assign(int i2, ByteBuffer byteBuffer) {
        __init(i2, byteBuffer);
        return this;
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        this.bb_pos = i2;
        this.bb = byteBuffer;
        int i3 = i2 - byteBuffer.getInt(i2);
        this.vtable_start = i3;
        this.vtable_size = this.bb.getShort(i3);
    }

    public ApplicationInfo applicationInfo(ApplicationInfo applicationInfo) {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return applicationInfo.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }

    public BoolSessionAttribute boolAttributes(BoolSessionAttribute boolSessionAttribute, int i2) {
        int i__offset = __offset(10);
        if (i__offset == 0) {
            return null;
        }
        return boolSessionAttribute.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public BoolSessionAttribute boolAttributesByKey(String str) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return BoolSessionAttribute.__lookup_by_key(null, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public int boolAttributesLength() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public DoubleSessionAttribute doubleAttributes(DoubleSessionAttribute doubleSessionAttribute, int i2) {
        int i__offset = __offset(8);
        if (i__offset == 0) {
            return null;
        }
        return doubleSessionAttribute.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public DoubleSessionAttribute doubleAttributesByKey(String str) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return DoubleSessionAttribute.__lookup_by_key(null, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public int doubleAttributesLength() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public HandledException handledExceptions(HandledException handledException, int i2) {
        int i__offset = __offset(12);
        if (i__offset == 0) {
            return null;
        }
        return handledException.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public int handledExceptionsLength() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public JsError jsErrors(JsError jsError, int i2) {
        int i__offset = __offset(18);
        if (i__offset == 0) {
            return null;
        }
        return jsError.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public int jsErrorsLength() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public LongSessionAttribute longAttributes(LongSessionAttribute longSessionAttribute, int i2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return null;
        }
        return longSessionAttribute.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public LongSessionAttribute longAttributesByKey(String str) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return LongSessionAttribute.__lookup_by_key(null, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public int longAttributesLength() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public RequestInformation requestInfo(RequestInformation requestInformation) {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return requestInformation.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }

    public StringSessionAttribute stringAttributes(StringSessionAttribute stringSessionAttribute, int i2) {
        int i__offset = __offset(4);
        if (i__offset == 0) {
            return null;
        }
        return stringSessionAttribute.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public StringSessionAttribute stringAttributesByKey(String str) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return StringSessionAttribute.__lookup_by_key(null, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public int stringAttributesLength() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public static HexAgentData getRootAsHexAgentData(ByteBuffer byteBuffer) {
        return getRootAsHexAgentData(byteBuffer, new HexAgentData());
    }

    public LongSessionAttribute longAttributesByKey(LongSessionAttribute longSessionAttribute, String str) {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return LongSessionAttribute.__lookup_by_key(longSessionAttribute, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public StringSessionAttribute stringAttributesByKey(StringSessionAttribute stringSessionAttribute, String str) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return StringSessionAttribute.__lookup_by_key(stringSessionAttribute, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public BoolSessionAttribute boolAttributesByKey(BoolSessionAttribute boolSessionAttribute, String str) {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return BoolSessionAttribute.__lookup_by_key(boolSessionAttribute, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public DoubleSessionAttribute doubleAttributesByKey(DoubleSessionAttribute doubleSessionAttribute, String str) {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return DoubleSessionAttribute.__lookup_by_key(doubleSessionAttribute, __vector(i__offset), str, this.bb);
        }
        return null;
    }

    public ApplicationInfo applicationInfo() {
        return applicationInfo(new ApplicationInfo());
    }

    public RequestInformation requestInfo() {
        return requestInfo(new RequestInformation());
    }

    public StringSessionAttribute stringAttributes(int i2) {
        return stringAttributes(new StringSessionAttribute(), i2);
    }

    public LongSessionAttribute longAttributes(int i2) {
        return longAttributes(new LongSessionAttribute(), i2);
    }

    public BoolSessionAttribute boolAttributes(int i2) {
        return boolAttributes(new BoolSessionAttribute(), i2);
    }

    public DoubleSessionAttribute doubleAttributes(int i2) {
        return doubleAttributes(new DoubleSessionAttribute(), i2);
    }

    public HandledException handledExceptions(int i2) {
        return handledExceptions(new HandledException(), i2);
    }

    public JsError jsErrors(int i2) {
        return jsErrors(new JsError(), i2);
    }
}
