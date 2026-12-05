package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.p0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lkotlin/collections/builders/SerializedMap;", "Ljava/io/Externalizable;", "<init>", "()V", "", "readResolve", "()Ljava/lang/Object;", "b", "kotlin/collections/builders/l", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SerializedMap implements Externalizable {

    @NotNull
    public static final l b = new l(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f87317a;

    public SerializedMap() {
        this.f87317a = p0.c();
    }

    private final Object readResolve() {
        return this.f87317a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        objectInput.getClass();
        byte b2 = objectInput.readByte();
        if (b2 != 0) {
            throw new InvalidObjectException(androidx.camera.camera2.internal.l.i(b2, "Unsupported flags value: "));
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            in.swiggy.android.widget.dish.compose.factory.d.c(i2, "Illegal size value: ");
            return;
        }
        MapBuilder mapBuilder = new MapBuilder(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            mapBuilder.put(objectInput.readObject(), objectInput.readObject());
        }
        this.f87317a = mapBuilder.b();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.f87317a.size());
        for (Map.Entry entry : this.f87317a.entrySet()) {
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }

    public SerializedMap(MapBuilder mapBuilder) {
        this.f87317a = mapBuilder;
    }
}
