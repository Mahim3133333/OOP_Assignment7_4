package controller;

import dao.CurrencyDao;
import dao.TransactionDao;
import entity.Currency;
import entity.Transaction;

import java.util.List;

public class CurrencyController {

    private CurrencyDao dao = new CurrencyDao();
    private TransactionDao transactionDao = new TransactionDao();

    public List<Currency> getCurrencies() {

        List<Currency> currencies = dao.findAll();

        if (currencies.isEmpty()) {
            dao.persist(new Currency("USD", "US Dollar", 1.0));
            dao.persist(new Currency("EUR", "Euro", 0.929887));
            dao.persist(new Currency("GBP", "British Pound", 0.776809));
            dao.persist(new Currency("JPY", "Japanese Yen", 161.865352));
            dao.persist(new Currency("CHF", "Swiss Franc", 0.865352));
            dao.persist(new Currency("CAD", "Canadian Dollar", 1.441975));
            dao.persist(new Currency("SEK", "Swedish Krona", 10.499814));
            dao.persist(new Currency("NOK", "Norwegian Krone", 10.014413));
            dao.persist(new Currency("BDT", "Bangladeshi Taka", 120.0));
            dao.persist(new Currency("AUD", "Australian Dollar", 1.50));

            currencies = dao.findAll();
        }

        return currencies;
    }

    public double convert(String input, Currency from, Currency to) {

        if (from == null || to == null) {
            throw new IllegalArgumentException("Please select currencies.");
        }

        double amount = Double.parseDouble(input);

        if (amount < 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException("Please enter a valid amount.");
        }

        Currency fromCurrency = dao.find(from.getAbbreviation());
        Currency toCurrency = dao.find(to.getAbbreviation());

        if (fromCurrency == null || toCurrency == null) {
            throw new IllegalArgumentException("Currency not found.");
        }

        double result = amount / fromCurrency.getRate()
                * toCurrency.getRate();

        Transaction transaction = new Transaction(
                amount, fromCurrency, toCurrency);

        transactionDao.persist(transaction);

        return result;
    }

    public void addCurrency(String abbreviation, String name, String input) {

        abbreviation = abbreviation.trim().toUpperCase(java.util.Locale.ROOT);
        name = name.trim();

        if (!abbreviation.matches("[A-Z]{3}") || name.isEmpty()
                || name.length() > 50) {
            throw new IllegalArgumentException("Invalid currency information.");
        }

        double rate = Double.parseDouble(input);

        if (rate <= 0 || !Double.isFinite(rate)) {
            throw new IllegalArgumentException("Invalid exchange rate.");
        }

        if (dao.find(abbreviation) != null) {
            throw new IllegalArgumentException("Currency already exists.");
        }

        Currency currency = new Currency(abbreviation, name, rate);
        dao.persist(currency);
    }
}