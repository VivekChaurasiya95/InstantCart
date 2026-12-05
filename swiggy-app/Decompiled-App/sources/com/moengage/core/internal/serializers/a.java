package com.moengage.core.internal.serializers;

import android.location.Location;
import com.facebook.appevents.c;
import com.facebook.internal.x;
import com.moengage.core.model.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.l;

/* JADX INFO: loaded from: classes.dex */
public final class a implements KSerializer {
    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return new Object();
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return x.u("JSONObject", new SerialDescriptor[0]);
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        obj.getClass();
        if (obj instanceof d) {
            encoder.e(d.Companion.serializer(), obj);
        } else if (!(obj instanceof Location)) {
            encoder.e(l.Companion.serializer(), c.F0(obj));
        } else {
            Location location = (Location) obj;
            encoder.e(d.Companion.serializer(), new d(location.getLatitude(), location.getLongitude()));
        }
    }
}
