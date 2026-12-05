package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f19659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DatagramPacket f19660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f19661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DatagramSocket f19662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MulticastSocket f19663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InetAddress f19664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19666m;

    public q0(int i2) {
        super(true);
        this.f19658e = i2;
        byte[] bArr = new byte[2000];
        this.f19659f = bArr;
        this.f19660g = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        this.f19661h = null;
        MulticastSocket multicastSocket = this.f19663j;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f19664k;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f19663j = null;
        }
        DatagramSocket datagramSocket = this.f19662i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f19662i = null;
        }
        this.f19664k = null;
        this.f19666m = 0;
        if (this.f19665l) {
            this.f19665l = false;
            d();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f19661h;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws UdpDataSource$UdpDataSourceException {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.f19666m;
        DatagramPacket datagramPacket = this.f19660g;
        if (i4 == 0) {
            try {
                DatagramSocket datagramSocket = this.f19662i;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f19666m = length;
                b(length);
            } catch (SocketTimeoutException e2) {
                throw new UdpDataSource$UdpDataSourceException(2002, e2);
            } catch (IOException e3) {
                throw new UdpDataSource$UdpDataSourceException(2001, e3);
            }
        }
        int length2 = datagramPacket.getLength();
        int i5 = this.f19666m;
        int iMin = Math.min(i5, i3);
        System.arraycopy(this.f19659f, length2 - i5, bArr, i2, iMin);
        this.f19666m -= iMin;
        return iMin;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) {
        Uri uri = mVar.f19612a;
        this.f19661h = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f19661h.getPort();
        e();
        try {
            this.f19664k = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f19664k, port);
            if (this.f19664k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f19663j = multicastSocket;
                multicastSocket.joinGroup(this.f19664k);
                this.f19662i = this.f19663j;
            } else {
                this.f19662i = new DatagramSocket(inetSocketAddress);
            }
            this.f19662i.setSoTimeout(this.f19658e);
            this.f19665l = true;
            f(mVar);
            return -1L;
        } catch (IOException e2) {
            throw new UdpDataSource$UdpDataSourceException(2001, e2);
        } catch (SecurityException e3) {
            throw new UdpDataSource$UdpDataSourceException(2006, e3);
        }
    }
}
