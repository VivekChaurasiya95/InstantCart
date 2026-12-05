package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.x0;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lkotlin/collections/builders/SerializedCollection;", "Ljava/io/Externalizable;", "<init>", "()V", "", "readResolve", "()Ljava/lang/Object;", "c", "kotlin/collections/builders/k", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SerializedCollection implements Externalizable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final k f87315c = new k(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Collection f87316a;
    public final int b;

    public SerializedCollection(int i2, Collection collection) {
        collection.getClass();
        this.f87316a = collection;
        this.b = i2;
    }

    private final Object readResolve() {
        return this.f87316a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Collection collectionA;
        objectInput.getClass();
        byte b = objectInput.readByte();
        int i2 = b & 1;
        if ((b & (-2)) != 0) {
            in.swiggy.android.widget.dish.compose.factory.d.c(b, "Unsupported flags value: ");
            return;
        }
        int i3 = objectInput.readInt();
        if (i3 < 0) {
            in.swiggy.android.widget.dish.compose.factory.d.c(i3, "Illegal size value: ");
            return;
        }
        int i4 = 0;
        if (i2 == 0) {
            ListBuilder listBuilder = new ListBuilder(i3);
            while (i4 < i3) {
                listBuilder.add(objectInput.readObject());
                i4++;
            }
            collectionA = z.a(listBuilder);
        } else {
            if (i2 != 1) {
                in.swiggy.android.widget.dish.compose.factory.d.c(i2, "Unsupported collection type tag: ");
                return;
            }
            SetBuilder setBuilder = new SetBuilder(i3);
            while (i4 < i3) {
                setBuilder.add(objectInput.readObject());
                i4++;
            }
            collectionA = x0.a(setBuilder);
        }
        this.f87316a = collectionA;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(this.b);
        objectOutput.writeInt(this.f87316a.size());
        Iterator it = this.f87316a.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    public SerializedCollection() {
        this(0, EmptyList.f87280a);
    }
}
