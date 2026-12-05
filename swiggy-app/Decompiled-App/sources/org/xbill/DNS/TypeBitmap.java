package org.xbill.DNS;

import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.Serializable;
import java.util.Iterator;
import java.util.TreeSet;
import org.jose4j.jwe.h;

/* JADX INFO: loaded from: classes8.dex */
final class TypeBitmap implements Serializable {
    private static final long serialVersionUID = -125354057735389003L;
    private TreeSet types;

    public TypeBitmap(DNSInput dNSInput) throws WireParseException {
        this();
        while (dNSInput.remaining() > 0) {
            if (dNSInput.remaining() < 2) {
                h.h("invalid bitmap descriptor");
                throw null;
            }
            int u8 = dNSInput.readU8();
            if (u8 < -1) {
                h.h("invalid ordering");
                throw null;
            }
            int u9 = dNSInput.readU8();
            if (u9 > dNSInput.remaining()) {
                h.h("invalid bitmap");
                throw null;
            }
            for (int i2 = 0; i2 < u9; i2++) {
                int u10 = dNSInput.readU8();
                if (u10 != 0) {
                    for (int i3 = 0; i3 < 8; i3++) {
                        if (((1 << (7 - i3)) & u10) != 0) {
                            this.types.add(Mnemonic.toInteger(a.a(i2, 8, u8 * 256, i3)));
                        }
                    }
                }
            }
        }
    }

    private static void mapToWire(DNSOutput dNSOutput, TreeSet treeSet, int i2) {
        int iIntValue = ((((Integer) treeSet.last()).intValue() & 255) / 8) + 1;
        int[] iArr = new int[iIntValue];
        dNSOutput.writeU8(i2);
        dNSOutput.writeU8(iIntValue);
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Integer) it.next()).intValue();
            int i3 = (iIntValue2 & 255) / 8;
            iArr[i3] = (1 << (7 - (iIntValue2 % 8))) | iArr[i3];
        }
        for (int i4 = 0; i4 < iIntValue; i4++) {
            dNSOutput.writeU8(iArr[i4]);
        }
    }

    public boolean empty() {
        return this.types.isEmpty();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.types.iterator();
        while (it.hasNext()) {
            stringBuffer.append(Type.string(((Integer) it.next()).intValue()));
            if (it.hasNext()) {
                stringBuffer.append(SafeJsonPrimitive.NULL_CHAR);
            }
        }
        return stringBuffer.toString();
    }

    public void toWire(DNSOutput dNSOutput) {
        if (this.types.size() == 0) {
            return;
        }
        TreeSet treeSet = new TreeSet();
        Iterator it = this.types.iterator();
        int i2 = -1;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            int i3 = iIntValue >> 8;
            if (i3 != i2) {
                if (treeSet.size() > 0) {
                    mapToWire(dNSOutput, treeSet, i2);
                    treeSet.clear();
                }
                i2 = i3;
            }
            treeSet.add(new Integer(iIntValue));
        }
        mapToWire(dNSOutput, treeSet, i2);
    }

    private TypeBitmap() {
        this.types = new TreeSet();
    }
}
