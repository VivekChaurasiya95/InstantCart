package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class q5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Dimension.RelativeDimensionReference> protoAdapter = Dimension.RelativeDimensionReference.ADAPTER;
        switch (i2) {
            case 0:
                return Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE;
            case 1:
                return Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH.INSTANCE;
            case 2:
                return Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT.INSTANCE;
            case 3:
                return Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE;
            case 4:
                return Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE;
            case 5:
                return Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE;
            case 6:
                return Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT.INSTANCE;
            default:
                return new Dimension.RelativeDimensionReference.Unrecognized(i2);
        }
    }
}
