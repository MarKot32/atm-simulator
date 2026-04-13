
void main() {

    BankAccount account1 = new BankAccount(2137, "ACC-001");
    Atm atm = new Atm(account1);
    atm.run();

}

