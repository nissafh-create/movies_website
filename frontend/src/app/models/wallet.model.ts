export interface Wallet {
    walletID: number;
    username: string;
    balance: number;
}

export interface WalletTransaction {
    transactionID: number;
    username: string;
    amount: number;
    type: string;
    description: string;
    createdAt: string;
}
