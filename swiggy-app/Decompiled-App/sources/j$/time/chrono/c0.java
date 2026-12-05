package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoField;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f86991a;
    public Object b;

    public c0(byte b, Object obj) {
        this.f86991a = b;
        this.b = obj;
    }

    private Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objOf;
        byte b = objectInput.readByte();
        this.f86991a = b;
        switch (b) {
            case 1:
                ConcurrentHashMap concurrentHashMap = a.f86987a;
                objOf = j.of(objectInput.readUTF());
                break;
            case 2:
                objOf = ((ChronoLocalDate) objectInput.readObject()).atTime((LocalTime) objectInput.readObject());
                break;
            case 3:
                objOf = ((ChronoLocalDateTime) objectInput.readObject()).atZone((ZoneOffset) objectInput.readObject()).B((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = v.f87028d;
                int i2 = objectInput.readInt();
                byte b2 = objectInput.readByte();
                byte b3 = objectInput.readByte();
                t.f87026c.getClass();
                objOf = new v(LocalDate.of(i2, b2, b3));
                break;
            case 5:
                w wVar = w.f87031d;
                objOf = w.p(objectInput.readByte());
                break;
            case 6:
                m mVar = (m) objectInput.readObject();
                int i3 = objectInput.readInt();
                byte b4 = objectInput.readByte();
                byte b5 = objectInput.readByte();
                mVar.getClass();
                objOf = new o(mVar, i3, b4, b5);
                break;
            case 7:
                int i4 = objectInput.readInt();
                byte b6 = objectInput.readByte();
                byte b7 = objectInput.readByte();
                y.f87036c.getClass();
                objOf = new a0(LocalDate.of(i4 + 1911, b6, b7));
                break;
            case 8:
                int i5 = objectInput.readInt();
                byte b8 = objectInput.readByte();
                byte b9 = objectInput.readByte();
                e0.f86995c.getClass();
                objOf = new g0(LocalDate.of(i5 - 543, b8, b9));
                break;
            case 9:
                int i6 = f.f86996e;
                objOf = new f(j.of(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.b = objOf;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.f86991a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                objectOutput.writeUTF(((a) obj).getId());
                return;
            case 2:
                e eVar = (e) obj;
                objectOutput.writeObject(eVar.f86994a);
                objectOutput.writeObject(eVar.b);
                return;
            case 3:
                i iVar = (i) obj;
                objectOutput.writeObject(iVar.f87005a);
                objectOutput.writeObject(iVar.b);
                objectOutput.writeObject(iVar.f87006c);
                return;
            case 4:
                v vVar = (v) obj;
                vVar.getClass();
                objectOutput.writeInt(vVar.g(ChronoField.YEAR));
                objectOutput.writeByte(vVar.g(ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(vVar.g(ChronoField.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((w) obj).f87033a);
                return;
            case 6:
                o oVar = (o) obj;
                objectOutput.writeObject(oVar.f87019a);
                objectOutput.writeInt(oVar.g(ChronoField.YEAR));
                objectOutput.writeByte(oVar.g(ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(oVar.g(ChronoField.DAY_OF_MONTH));
                return;
            case 7:
                a0 a0Var = (a0) obj;
                a0Var.getClass();
                objectOutput.writeInt(a0Var.g(ChronoField.YEAR));
                objectOutput.writeByte(a0Var.g(ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(a0Var.g(ChronoField.DAY_OF_MONTH));
                return;
            case 8:
                g0 g0Var = (g0) obj;
                g0Var.getClass();
                objectOutput.writeInt(g0Var.g(ChronoField.YEAR));
                objectOutput.writeByte(g0Var.g(ChronoField.MONTH_OF_YEAR));
                objectOutput.writeByte(g0Var.g(ChronoField.DAY_OF_MONTH));
                return;
            case 9:
                f fVar = (f) obj;
                objectOutput.writeUTF(fVar.f86997a.getId());
                objectOutput.writeInt(fVar.b);
                objectOutput.writeInt(fVar.f86998c);
                objectOutput.writeInt(fVar.f86999d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    public c0() {
    }
}
