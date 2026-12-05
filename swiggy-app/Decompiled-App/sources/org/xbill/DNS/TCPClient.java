package org.xbill.DNS;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;

/* JADX INFO: loaded from: classes8.dex */
final class TCPClient extends Client {
    public TCPClient(long j2) throws IOException {
        super(SocketChannel.open(), j2);
    }

    private byte[] _recv(int i2) throws IOException {
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        byte[] bArr = new byte[i2];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.key.interestOps(1);
        int i3 = 0;
        while (true) {
            SelectionKey selectionKey = this.key;
            if (i3 >= i2) {
                if (selectionKey.isValid()) {
                    this.key.interestOps(0);
                }
                return bArr;
            }
            try {
                if (selectionKey.isReadable()) {
                    long j2 = socketChannel.read(byteBufferWrap);
                    if (j2 < 0) {
                        throw new EOFException();
                    }
                    i3 += (int) j2;
                    if (i3 < i2 && System.currentTimeMillis() > this.endTime) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    Client.blockUntil(this.key, this.endTime);
                }
            } catch (Throwable th) {
                if (this.key.isValid()) {
                    this.key.interestOps(0);
                }
                throw th;
            }
        }
    }

    public static byte[] sendrecv(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j2) throws IOException {
        TCPClient tCPClient = new TCPClient(j2);
        if (socketAddress != null) {
            try {
                tCPClient.bind(socketAddress);
            } finally {
                tCPClient.cleanup();
            }
        }
        tCPClient.connect(socketAddress2);
        tCPClient.send(bArr);
        return tCPClient.recv();
    }

    public void bind(SocketAddress socketAddress) throws IOException {
        ((SocketChannel) this.key.channel()).socket().bind(socketAddress);
    }

    public void connect(SocketAddress socketAddress) throws IOException {
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        if (socketChannel.connect(socketAddress)) {
            return;
        }
        this.key.interestOps(8);
        while (true) {
            try {
                boolean zFinishConnect = socketChannel.finishConnect();
                SelectionKey selectionKey = this.key;
                if (!zFinishConnect) {
                    if (!selectionKey.isConnectable()) {
                        Client.blockUntil(this.key, this.endTime);
                    }
                }
            } finally {
                if (this.key.isValid()) {
                    this.key.interestOps(0);
                }
            }
        }
    }

    public byte[] recv() throws IOException {
        byte[] bArr_recv = _recv(2);
        byte[] bArr_recv2 = _recv(((bArr_recv[0] & 255) << 8) + (bArr_recv[1] & 255));
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        Client.verboseLog("TCP read", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), bArr_recv2);
        return bArr_recv2;
    }

    public void send(byte[] bArr) throws IOException {
        SocketChannel socketChannel = (SocketChannel) this.key.channel();
        Client.verboseLog("TCP write", socketChannel.socket().getLocalSocketAddress(), socketChannel.socket().getRemoteSocketAddress(), bArr);
        ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & 255)}), ByteBuffer.wrap(bArr)};
        this.key.interestOps(4);
        int i2 = 0;
        while (true) {
            try {
                int length = bArr.length + 2;
                SelectionKey selectionKey = this.key;
                if (i2 >= length) {
                    if (selectionKey.isValid()) {
                        this.key.interestOps(0);
                        return;
                    }
                    return;
                } else if (selectionKey.isWritable()) {
                    long jWrite = socketChannel.write(byteBufferArr);
                    if (jWrite < 0) {
                        throw new EOFException();
                    }
                    i2 += (int) jWrite;
                    if (i2 < bArr.length + 2 && System.currentTimeMillis() > this.endTime) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    Client.blockUntil(this.key, this.endTime);
                }
            } catch (Throwable th) {
                if (this.key.isValid()) {
                    this.key.interestOps(0);
                }
                throw th;
            }
        }
    }
}
