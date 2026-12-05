package io.ktor.utils.io;

import io.ktor.http.Url;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.Metadata;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u000f\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/utils/io/DefaultJvmSerializerReplacement;", "", "T", "Ljava/io/Externalizable;", "readResolve", "()Ljava/lang/Object;", "ktor-io"}, k = 1, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DefaultJvmSerializerReplacement<T> implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JvmSerializer f86378a;
    public Url b;

    private final Object readResolve() {
        Url url = this.b;
        url.getClass();
        return url;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws ClassNotFoundException, IOException {
        objectInput.getClass();
        Object object = objectInput.readObject();
        object.getClass();
        this.f86378a = (JvmSerializer) object;
        Object object2 = objectInput.readObject();
        object2.getClass();
        this.b = in.swiggy.android.instamart_widgets.di.b.j(x.m((byte[]) object2));
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeObject(this.f86378a);
        this.f86378a.getClass();
        Url url = this.b;
        url.getClass();
        objectOutput.writeObject(x.o(url.f86110e));
    }
}
