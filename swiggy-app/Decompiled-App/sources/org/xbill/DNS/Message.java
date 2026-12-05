package org.xbill.DNS;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class Message implements Cloneable {
    private Header header;
    private List[] sections;
    int sig0start;
    private int size;
    int tsigState;
    int tsigstart;
    private static Record[] emptyRecordArray = new Record[0];
    private static RRset[] emptyRRsetArray = new RRset[0];

    public Message(DNSInput dNSInput) throws IOException {
        this(new Header(dNSInput));
        boolean z = this.header.getOpcode() == 5;
        boolean flag = this.header.getFlag(6);
        for (int i2 = 0; i2 < 4; i2++) {
            try {
                int count = this.header.getCount(i2);
                if (count > 0) {
                    this.sections[i2] = new ArrayList(count);
                }
                for (int i3 = 0; i3 < count; i3++) {
                    int iCurrent = dNSInput.current();
                    Record recordFromWire = Record.fromWire(dNSInput, i2, z);
                    this.sections[i2].add(recordFromWire);
                    if (i2 == 3) {
                        if (recordFromWire.getType() == 250) {
                            this.tsigstart = iCurrent;
                        }
                        if (recordFromWire.getType() == 24 && ((SIGRecord) recordFromWire).getTypeCovered() == 0) {
                            this.sig0start = iCurrent;
                        }
                    }
                }
            } catch (WireParseException e2) {
                if (!flag) {
                    throw e2;
                }
            }
        }
        this.size = dNSInput.current();
    }

    public static Message newQuery(Record record) {
        Message message = new Message();
        message.header.setOpcode(0);
        message.header.setFlag(7);
        message.addRecord(record, 0);
        return message;
    }

    private static boolean sameSet(Record record, Record record2) {
        return record.getRRsetType() == record2.getRRsetType() && record.getDClass() == record2.getDClass() && record.getName().equals(record2.getName());
    }

    private int sectionToWire(DNSOutput dNSOutput, int i2, Compression compression, int i3) {
        int size = this.sections[i2].size();
        int iCurrent = dNSOutput.current();
        int i4 = 0;
        Record record = null;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Record record2 = (Record) this.sections[i2].get(i6);
            if (i2 != 3 || !(record2 instanceof OPTRecord)) {
                if (record != null && !sameSet(record2, record)) {
                    iCurrent = dNSOutput.current();
                    i4 = i5;
                }
                record2.toWire(dNSOutput, i2, compression);
                if (dNSOutput.current() > i3) {
                    dNSOutput.jump(iCurrent);
                    return size - i4;
                }
                i5++;
                record = record2;
            }
        }
        return size - i5;
    }

    private boolean toWire(DNSOutput dNSOutput, int i2) {
        byte[] wire;
        if (i2 < 12) {
            return false;
        }
        OPTRecord opt = getOPT();
        if (opt != null) {
            wire = opt.toWire(3);
            i2 -= wire.length;
        } else {
            wire = null;
        }
        int iCurrent = dNSOutput.current();
        this.header.toWire(dNSOutput);
        Compression compression = new Compression();
        int flagsByte = this.header.getFlagsByte();
        int count = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            if (this.sections[i3] != null) {
                int iSectionToWire = sectionToWire(dNSOutput, i3, compression, i2);
                if (iSectionToWire != 0 && i3 != 3) {
                    flagsByte = Header.setFlag(flagsByte, 6, true);
                    int i4 = iCurrent + 4;
                    dNSOutput.writeU16At(this.header.getCount(i3) - iSectionToWire, (i3 * 2) + i4);
                    for (int i5 = i3 + 1; i5 < 3; i5++) {
                        dNSOutput.writeU16At(0, (i5 * 2) + i4);
                    }
                    break;
                }
                if (i3 == 3) {
                    count = this.header.getCount(i3) - iSectionToWire;
                }
            }
        }
        if (wire != null) {
            dNSOutput.writeByteArray(wire);
            count++;
        }
        if (flagsByte != this.header.getFlagsByte()) {
            dNSOutput.writeU16At(flagsByte, iCurrent + 2);
        }
        if (count != this.header.getCount(3)) {
            dNSOutput.writeU16At(count, iCurrent + 10);
        }
        return true;
    }

    public void addRecord(Record record, int i2) {
        List[] listArr = this.sections;
        if (listArr[i2] == null) {
            listArr[i2] = new LinkedList();
        }
        this.header.incCount(i2);
        this.sections[i2].add(record);
    }

    public Object clone() {
        Message message = new Message();
        int i2 = 0;
        while (true) {
            List[] listArr = this.sections;
            if (i2 >= listArr.length) {
                message.header = (Header) this.header.clone();
                message.size = this.size;
                return message;
            }
            if (listArr[i2] != null) {
                message.sections[i2] = new LinkedList(this.sections[i2]);
            }
            i2++;
        }
    }

    public Header getHeader() {
        return this.header;
    }

    public OPTRecord getOPT() {
        for (Record record : getSectionArray(3)) {
            if (record instanceof OPTRecord) {
                return (OPTRecord) record;
            }
        }
        return null;
    }

    public Record getQuestion() {
        List list = this.sections[0];
        if (list == null || list.size() == 0) {
            return null;
        }
        return (Record) list.get(0);
    }

    public int getRcode() {
        int rcode = this.header.getRcode();
        OPTRecord opt = getOPT();
        return opt != null ? rcode + (opt.getExtendedRcode() << 4) : rcode;
    }

    public Record[] getSectionArray(int i2) {
        List list = this.sections[i2];
        return list == null ? emptyRecordArray : (Record[]) list.toArray(new Record[list.size()]);
    }

    public RRset[] getSectionRRsets(int i2) {
        if (this.sections[i2] == null) {
            return emptyRRsetArray;
        }
        LinkedList linkedList = new LinkedList();
        Record[] sectionArray = getSectionArray(i2);
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < sectionArray.length; i3++) {
            Name name = sectionArray[i3].getName();
            if (!hashSet.contains(name)) {
                linkedList.add(new RRset(sectionArray[i3]));
                hashSet.add(name);
                break;
                break;
            }
            int size = linkedList.size() - 1;
            while (true) {
                if (size < 0) {
                    linkedList.add(new RRset(sectionArray[i3]));
                    hashSet.add(name);
                    break;
                }
                RRset rRset = (RRset) linkedList.get(size);
                if (rRset.getType() == sectionArray[i3].getRRsetType() && rRset.getDClass() == sectionArray[i3].getDClass() && rRset.getName().equals(name)) {
                    rRset.addRR(sectionArray[i3]);
                    break;
                }
                size--;
            }
        }
        return (RRset[]) linkedList.toArray(new RRset[linkedList.size()]);
    }

    public TSIGRecord getTSIG() {
        int count = this.header.getCount(3);
        if (count == 0) {
            return null;
        }
        Record record = (Record) this.sections[3].get(count - 1);
        if (record.type != 250) {
            return null;
        }
        return (TSIGRecord) record;
    }

    public boolean isSigned() {
        int i2 = this.tsigState;
        return i2 == 3 || i2 == 1 || i2 == 4;
    }

    public boolean isVerified() {
        return this.tsigState == 1;
    }

    public int numBytes() {
        return this.size;
    }

    public String sectionToString(int i2) {
        if (i2 > 3) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Record record : getSectionArray(i2)) {
            if (i2 == 0) {
                StringBuffer stringBuffer2 = new StringBuffer(";;\t");
                stringBuffer2.append(record.name);
                stringBuffer.append(stringBuffer2.toString());
                StringBuffer stringBuffer3 = new StringBuffer(", type = ");
                stringBuffer3.append(Type.string(record.type));
                stringBuffer.append(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer(", class = ");
                stringBuffer4.append(DClass.string(record.dclass));
                stringBuffer.append(stringBuffer4.toString());
            } else {
                stringBuffer.append(record);
            }
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        OPTRecord opt = getOPT();
        Header header = this.header;
        if (opt != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(header.toStringWithRcode(getRcode()));
            stringBuffer2.append("\n");
            stringBuffer.append(stringBuffer2.toString());
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(header);
            stringBuffer3.append("\n");
            stringBuffer.append(stringBuffer3.toString());
        }
        if (isSigned()) {
            stringBuffer.append(";; TSIG ");
            if (isVerified()) {
                stringBuffer.append("ok");
            } else {
                stringBuffer.append("invalid");
            }
            stringBuffer.append('\n');
        }
        for (int i2 = 0; i2 < 4; i2++) {
            if (this.header.getOpcode() != 5) {
                StringBuffer stringBuffer4 = new StringBuffer(";; ");
                stringBuffer4.append(Section.longString(i2));
                stringBuffer4.append(":\n");
                stringBuffer.append(stringBuffer4.toString());
            } else {
                StringBuffer stringBuffer5 = new StringBuffer(";; ");
                stringBuffer5.append(Section.updString(i2));
                stringBuffer5.append(":\n");
                stringBuffer.append(stringBuffer5.toString());
            }
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(sectionToString(i2));
            stringBuffer6.append("\n");
            stringBuffer.append(stringBuffer6.toString());
        }
        StringBuffer stringBuffer7 = new StringBuffer(";; Message size: ");
        stringBuffer7.append(numBytes());
        stringBuffer7.append(" bytes");
        stringBuffer.append(stringBuffer7.toString());
        return stringBuffer.toString();
    }

    public Message(int i2) {
        this(new Header(i2));
    }

    public Message() {
        this(new Header());
    }

    private Message(Header header) {
        this.sections = new List[4];
        this.header = header;
    }

    public Message(byte[] bArr) throws IOException {
        this(new DNSInput(bArr));
    }

    public byte[] toWire(int i2) {
        DNSOutput dNSOutput = new DNSOutput();
        toWire(dNSOutput, i2);
        this.size = dNSOutput.current();
        return dNSOutput.toByteArray();
    }
}
